package com.invoice.gen.InvoiceGenerator.auth;

import com.invoice.gen.InvoiceGenerator.auth.jwt.JwtUtils;
import com.invoice.gen.InvoiceGenerator.dto.UserRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth/v1/")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    @PostMapping("login")
    public ResponseEntity<?> login(@RequestBody @Valid AuthRequest request){
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUserEmail(),request.getUserPass())
            );

            UserRequest userData = (UserRequest) authentication.getPrincipal();

            String token = jwtUtils.getToken(userData);
            return new ResponseEntity<>(new AuthResponse(token,userData.getUsername(),HttpStatus.OK.value()), HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(new AuthResponse(null,null,HttpStatus.NOT_FOUND.value()), HttpStatus.NOT_FOUND);
        }
    }
}
