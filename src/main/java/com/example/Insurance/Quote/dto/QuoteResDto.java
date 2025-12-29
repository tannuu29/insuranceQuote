package com.example.Insurance.Quote.dto;

import lombok.Data;

@Data
public class QuoteResDto {
    private Long id;
    private Integer clientAge;
    private Double coverageAmount;
    private Double basePremium;
    private Double finalPremium;
}
