package com.temi.book_library.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class CreateUserDto {
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "firstName is required")
    private  String firstName;

    private  String lastName;

    @NotBlank(message = "password is required")
    private  String password;

    private  String bio;

    // how do we validate that it's a valid phone number format
    private String phoneNumber;

    // how do we validate that its a valid url
    private String picture;


}
