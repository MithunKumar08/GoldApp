package com.invoice.gen.InvoiceGenerator.auth;

import com.invoice.gen.InvoiceGenerator.dto.UserRequest;
import com.invoice.gen.InvoiceGenerator.entity.UserEntity;
import com.invoice.gen.InvoiceGenerator.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomUserDetailService implements UserDetailsService {

    private final UserRepo userRepo;
    private final ModelMapper modelMapper;

    @Override
    public UserDetails loadUserByUsername(String userEmail) throws UsernameNotFoundException {
        UserEntity userData = (UserEntity) userRepo.findByuserEmail(userEmail).orElseThrow();
        UserRequest response = modelMapper.map(userData, UserRequest.class);
        return response;
    }
}
