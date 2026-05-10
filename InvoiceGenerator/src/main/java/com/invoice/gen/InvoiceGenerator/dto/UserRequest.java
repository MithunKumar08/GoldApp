package com.invoice.gen.InvoiceGenerator.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@RequiredArgsConstructor
public class UserRequest implements UserDetails {

    @NotBlank(message = "UserName Required")
    @Pattern(
            regexp = "^[A-Za-z]{6,}$",
            message = "UserName must have Min 6 Characters"
    )
    private String userName;
    @NotBlank(message = "Password Required")
    @Pattern(
            regexp = "^[A-Za-z]{6,}([0-9]+|[@#$%^&+=!]+)$",
            message = "Password must have Min 6 Char and Min 1 Number OR Special Character"
    )
    private String userPass;
    @NotBlank(message = "Email Required")
    @Email(message = "Email is Invalid")
    private String userEmail;
    @NotBlank(message = "Mobile Number Required")
    @Pattern(
            regexp = "^[6-9][0-9]{9}$",
            message = "Provide Valid Mobile Number"
    )
    private String mobileNo;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public @Nullable String getPassword() {
        return this.userPass;
    }

    @Override
    public String getUsername() {
        return this.userName;
    }

    public String getUserPass() {
        return userPass;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setUserPass(String userPass) {
        this.userPass = userPass;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }
}
