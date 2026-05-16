package com.flyaway.security;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class JwtService {
    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expiration-minutes}")
    private Long expirationMinutes;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public String generateToken(String email) {
        try {
            long now = Instant.now().getEpochSecond();
            long exp = now + expirationMinutes * 60;

            Map<String, Object> header = new LinkedHashMap<>();
            header.put("alg", "HS256");
            header.put("typ", "JWT");

            Map<String, Object> payload = new LinkedHashMap<>();
            payload.put("sub", email);
            payload.put("iat", now);
            payload.put("exp", exp);

            String encodedHeader = base64Url(objectMapper.writeValueAsBytes(header));
            String encodedPayload = base64Url(objectMapper.writeValueAsBytes(payload));
            String data = encodedHeader + "." + encodedPayload;
            return data + "." + sign(data);
        } catch (Exception exception) {
            throw new IllegalStateException("Cannot generate JWT", exception);
        }
    }

    public boolean isValid(String token) {
        try {
            String[] parts = token.split("\\.");
            if (parts.length != 3) {
                return false;
            }
            String data = parts[0] + "." + parts[1];
            String expected = sign(data);
            boolean signatureOk = MessageDigest.isEqual(
                    expected.getBytes(StandardCharsets.UTF_8),
                    parts[2].getBytes(StandardCharsets.UTF_8)
            );
            if (!signatureOk) {
                return false;
            }
            Map<String, Object> payload = payload(parts[1]);
            Object expObj = payload.get("exp");
            if (!(expObj instanceof Number exp)) {
                return false;
            }
            return Instant.now().getEpochSecond() < exp.longValue();
        } catch (Exception exception) {
            return false;
        }
    }

    public String subject(String token) {
        try {
            String[] parts = token.split("\\.");
            Object subject = payload(parts[1]).get("sub");
            return subject == null ? null : subject.toString();
        } catch (Exception exception) {
            return null;
        }
    }

    private Map<String, Object> payload(String encodedPayload) throws Exception {
        byte[] decoded = Base64.getUrlDecoder().decode(encodedPayload);
        return objectMapper.readValue(decoded, new TypeReference<>() {});
    }

    private String sign(String data) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
        return base64Url(mac.doFinal(data.getBytes(StandardCharsets.UTF_8)));
    }

    private String base64Url(byte[] bytes) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
