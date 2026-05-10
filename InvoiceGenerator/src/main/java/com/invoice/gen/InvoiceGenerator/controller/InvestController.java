package com.invoice.gen.InvoiceGenerator.controller;

import com.invoice.gen.InvoiceGenerator.dto.InvestRequestDto;
import com.invoice.gen.InvoiceGenerator.dto.UserRequest;
import com.invoice.gen.InvoiceGenerator.entity.UserEntity;
import com.invoice.gen.InvoiceGenerator.service.InvestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/invest/v1")
public class InvestController {

    private final InvestService investService;

    @PostMapping("/add")
    public ResponseEntity<String> addAmount(@RequestBody @Valid InvestRequestDto request, @AuthenticationPrincipal UserEntity user){
        return investService.addAmount(request,user);
    }
}
