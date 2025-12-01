package com.librarymanagementsystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RequestUserDto {

    @NotBlank(message = "Usernmae must not be Null")
    @Pattern(regexp = "^[A-Za-z0-9_.@#$%]{4,10}$",message = "Username must be 4–10 characters and may contain letters, numbers, and _ . @ # $ %"
    )
    private String userName;

    @NotBlank(message = "Password not be null ")
    @Size(min = 6, max = 20,message = "must be bettween 6 to 20")
    private String password;
    @Email
    @NotBlank
    private String email;
    @NotBlank
    @Size(min = 10,max = 10 ,message = "10 digit is required")
    private String phoneNumber;

}
