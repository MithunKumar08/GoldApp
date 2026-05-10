package com.invoice.gen.InvoiceGenerator.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthRequest {

    @NotBlank(message = "Email Required")
    @Email(message = "Email is Invalid")
    private String userEmail;
//@NotBlank(message = "UserName Required")
//@Pattern(
//        regexp = "^[A-Za-z]{6,}$",
//        message = "UserName must have Min 6 Characters"
//)
//private String userName;
    @NotBlank(message = "Password Required")
    @Pattern(
            regexp = "^[A-Za-z]{6,}([0-9]+|[@#$%^&+=!]+)$",
            message = "Password must have Min 6 Char and Min 1 Number OR Special Character"
    )
    private String userPass;
}
