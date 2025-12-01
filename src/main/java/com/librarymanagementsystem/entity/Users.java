package com.librarymanagementsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private long userId;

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
    @Digits(fraction = 0, integer = 10)
    private String phoneNumber;

}
