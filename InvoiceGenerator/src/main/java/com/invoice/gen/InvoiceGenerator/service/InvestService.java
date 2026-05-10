package com.invoice.gen.InvoiceGenerator.service;

import com.invoice.gen.InvoiceGenerator.dto.InvestRequestDto;
import com.invoice.gen.InvoiceGenerator.entity.InvestEntity;
import com.invoice.gen.InvoiceGenerator.entity.UserEntity;
import com.invoice.gen.InvoiceGenerator.exceptions.InvestFailedException;
import com.invoice.gen.InvoiceGenerator.repo.InvestRepo;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InvestService {

    private final InvestRepo investRepo;

    @Transactional
    public ResponseEntity<String> addAmount(@Valid InvestRequestDto request, UserEntity user) {
        try{
            InvestEntity investDao = new InvestEntity();
            investDao.setTransactionId(UUID.randomUUID().toString());
            investDao.setAmount(request.getAmount());
            investDao.setStatus(request.getStatus());
            investDao.setPaymentMode(request.getPaymentMode());
            investDao.setUserId(user.getUserId());
            investDao.setCreatedDate(new Date());
            investRepo.save(investDao);
            return new ResponseEntity<>("Invested Successfully", HttpStatus.CREATED);

        } catch (InvestFailedException e) {
            transactionFailed(request,user);
            throw new InvestFailedException("Transaction Failed!!");
        }
    }

    private void transactionFailed(@Valid InvestRequestDto request, UserEntity user) {
        InvestEntity investDao = new InvestEntity();
        investDao.setTransactionId(UUID.randomUUID().toString());
        investDao.setAmount(request.getAmount());
        investDao.setStatus("Failed");
        investDao.setPaymentMode(request.getPaymentMode());
        investDao.setUserId(user.getUserId());
        investDao.setCreatedDate(new Date());
        investRepo.save(investDao);
    }
}
