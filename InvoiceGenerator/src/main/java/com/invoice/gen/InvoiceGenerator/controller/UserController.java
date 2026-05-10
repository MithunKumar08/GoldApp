package com.invoice.gen.InvoiceGenerator.controller;

import com.invoice.gen.InvoiceGenerator.dto.UserRequest;
import com.invoice.gen.InvoiceGenerator.entity.UserEntity;
import com.invoice.gen.InvoiceGenerator.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/v1/")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("register")
    public ResponseEntity<String> createNewUser(@RequestBody @Valid UserRequest user){
       return userService.createUser(user);
    }

    @PutMapping("updateUser/{id}")
    public ResponseEntity<String> updateUser(@RequestBody UserRequest user, @PathVariable("id") Long userId){
        try {
            return userService.updateUser(user,userId);
        }catch (Exception e){
            return new ResponseEntity<>("Something went wrong",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("getAllUsers")
    public ResponseEntity<List<UserEntity>> getAllUsers(){
        try {
            return userService.getAllUser();
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @GetMapping("getUser/{id}")
    public ResponseEntity<UserEntity> getAllUsers(@PathVariable("id") Long userId){
        try {
            return userService.getUser(userId);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
