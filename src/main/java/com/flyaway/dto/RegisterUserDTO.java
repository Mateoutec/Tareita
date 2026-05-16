package com.flyaway.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class RegisterUserDTO {
    @NotBlank
    @JsonAlias({"name", "nombre"})
    @Pattern(regexp = ".*[A-Z].*", message = "firstName must contain at least one upper case letter A-Z")
    private String firstName;

    @NotBlank
    @JsonAlias({"last_name", "lastname", "surname", "apellido"})
    @Pattern(regexp = ".*[A-Z].*", message = "lastName must contain at least one upper case letter A-Z")
    private String lastName;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).{8,}$", message = "password must be at least 8 characters and contain at least one letter and one number")
    private String password;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
