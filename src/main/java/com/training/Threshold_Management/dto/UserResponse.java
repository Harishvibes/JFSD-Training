package com.training.Threshold_Management.dto;

public record UserResponse(
    Integer id,
    String firstName,
    String lastName,
    String email,
    String mobileNumber
) {
}
