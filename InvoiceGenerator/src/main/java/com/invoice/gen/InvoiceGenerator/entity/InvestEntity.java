package com.invoice.gen.InvoiceGenerator.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Data
@RequiredArgsConstructor
@NoArgsConstructor
public class InvestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long investId;
    private String transactionId;
    private Long userId;
    private BigDecimal amount;
    private String paymentMode;
    private String status;
    private Date createdDate;
}
