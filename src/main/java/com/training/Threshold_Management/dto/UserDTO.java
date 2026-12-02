package com.training.Threshold_Management.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserDTO {
@NotBlank (message = "First name is Required")
@Size(max=50,message="First name must not exceed 50 characters")
private String firstname;

@NotBlank (message = "last name is required")
@Size (max=50,message="Last name must not exceed 50 characters")
private String lastname;

@NotBlank (message = "Email is Required")
@Email (message = "Enter a valid Email")
private String email;

@NotBlank (message="password is required")
@Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).*$",
        message = "Password must contain at least one uppercase letter, one lowercase letter, one number and one special character"
    )
    private String password;

public String getEmail() {
    return email;
}

public String getFirstname() {
    return firstname;
}

public String getLastname() {
    return lastname;
}

public String getPassword() {
    return password;
}

public void setFirstname(String firstname) {
    this.firstname = firstname;
}

public void setLastname(String lastname) {
    this.lastname = lastname;
}

public void setEmail(String email) {
    this.email = email;
}

public void setPassword(String password) {
    this.password = password;
}
}
