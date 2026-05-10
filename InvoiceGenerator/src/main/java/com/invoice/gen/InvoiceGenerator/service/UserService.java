package com.invoice.gen.InvoiceGenerator.service;

import com.invoice.gen.InvoiceGenerator.dto.UserRequest;
import com.invoice.gen.InvoiceGenerator.entity.UserEntity;
import com.invoice.gen.InvoiceGenerator.exceptions.UserAlreadyExistsException;
import com.invoice.gen.InvoiceGenerator.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    public ResponseEntity<String> createUser(UserRequest user) {

        if(user == null){
            return new ResponseEntity<>(
                    "User Creation Failed",
                    HttpStatus.BAD_REQUEST);
        }

        Optional<?> existingUser =
                userRepo.findByUserName(user.getUsername());

        Optional<?> existingEmail = userRepo.findByuserEmail(user.getUserEmail());

        if(existingUser.isPresent() || existingEmail.isPresent()){
            throw new UserAlreadyExistsException(
                    "User Already Exists !!");
        }

        UserEntity userDAO =
                modelMapper.map(user, UserEntity.class);
        userDAO.setUserPass(passwordEncoder.encode(user.getUserPass()));
        userDAO.setCreatedBy(user.getUsername());
        userDAO.setCreatedDate(new Date());
        userDAO.setLastUpdatedBy(user.getUsername());
        userDAO.setLastUpdatedDate(new Date());

        userRepo.save(userDAO);

        return new ResponseEntity<>(
                "User Created Successfully",
                HttpStatus.CREATED);
    }

    public ResponseEntity<String> updateUser(UserRequest user, Long userId) {
        try{
            if(user != null && userId != null){
                Optional<UserEntity> userData = userRepo.findById(userId) ;
                if(userData.isPresent()) {
                    UserEntity updatedUser = userData.get();
                    updatedUser.setUserName(user.getUsername());
                    updatedUser.setUserPass(user.getUserPass());
                    updatedUser.setUserEmail(user.getUserEmail());
                    updatedUser.setMobileNo(user.getMobileNo());
                    userRepo.save(updatedUser);
                    return new ResponseEntity<>("User Updated Successfully for ID: "+ userId,HttpStatus.OK);
                } else return new ResponseEntity<>("User Not Found with ID: "+ userId,HttpStatus.BAD_REQUEST);
            }else return new ResponseEntity<>("Please Provide valid Input: ",HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ResponseEntity<List<UserEntity>> getAllUser() {
        try{

            return new ResponseEntity<>(userRepo.findAll(),HttpStatus.OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ResponseEntity<UserEntity> getUser(Long userId) {
        try{
            Optional<UserEntity> userData = Optional.of(userRepo.findById(userId).orElseThrow());
            return new ResponseEntity<>(userData.get(), HttpStatus.OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
