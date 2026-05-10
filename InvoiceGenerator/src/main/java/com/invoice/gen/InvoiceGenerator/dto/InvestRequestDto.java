package com.invoice.gen.InvoiceGenerator.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InvestRequestDto {

    private String transactionId;
    private Long userId;
    @DecimalMin(value = "100", message = "Min Amount Should be 100")
    @Digits(integer = 7, fraction = 2)
    private BigDecimal amount;
    private String paymentMode;
    @Pattern(regexp = "Inprogress|Success|Failed")
    private String status;
    private Date createdDate;

}
