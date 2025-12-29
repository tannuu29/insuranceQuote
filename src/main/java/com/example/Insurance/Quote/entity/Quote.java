package com.example.Insurance.Quote.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Quote {
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private Long id;
    private Integer clientAge;
    private Double coverageAmount;
    private Double basePremium;
    private Double finalPremium;
}
