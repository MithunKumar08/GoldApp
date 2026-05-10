package com.invoice.gen.InvoiceGenerator.repo;

import com.invoice.gen.InvoiceGenerator.entity.UserEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<UserEntity,Long> {


    Optional<?> findByUserName(@NotBlank(message = "UserName Required") @Pattern(
            regexp = "^[A-Za-z]{6,}$",
            message = "UserName must have Min 6 Characters"
    ) String userName);

    Optional<?> findByuserEmail(@NotBlank(message = "Email Required") @Email(message = "Email is Invalid") String userEmail);


}
