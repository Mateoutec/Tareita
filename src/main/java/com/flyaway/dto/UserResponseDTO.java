package com.flyaway.dto;

import com.flyaway.model.Customer;

public class UserResponseDTO {
    private String id;
    private String firstName;
    private String lastName;
    private String email;

    public static UserResponseDTO from(Customer user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.id = String.valueOf(user.getId());
        dto.firstName = user.getFirstName();
        dto.lastName = user.getLastName();
        dto.email = user.getEmail();
        return dto;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
