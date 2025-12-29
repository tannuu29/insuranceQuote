package com.example.Insurance.Quote.service;

import com.example.Insurance.Quote.dto.QuoteReqDto;
import com.example.Insurance.Quote.dto.QuoteResDto;
import com.example.Insurance.Quote.entity.Quote;
import com.example.Insurance.Quote.exception.QuoteNotFoundException;
import com.example.Insurance.Quote.repository.QuoteRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuoteService {
    @Autowired
    private QuoteRepo quoteRepo;

    //Method for adding new Quote
    public String saveQuote(QuoteReqDto quoteReqDto){
        Quote quote = new Quote();

        quote.setClientAge(quoteReqDto.getClientAge());
        quote.setCoverageAmount(quoteReqDto.getCoverageAmount());

        Double basePremium = calPremium(quote.getClientAge(), quote.getCoverageAmount());
        Double finalPremium = basePremium;

        quote.setBasePremium(basePremium);
        quote.setFinalPremium(finalPremium);
        quote = quoteRepo.save(quote);
        return "Insurance Quote " + quote.getId() + " has been recorded.";
    }

    //Method for retrieving quote by id
    public QuoteResDto getQuote(Long id){
//        Quote quote = quoteRepo.findById(id).orElse(null);
        Quote quote = quoteRepo.findById(id).orElseThrow(()-> new QuoteNotFoundException("Quote with id " + id + " not found"));
        QuoteResDto quoteResDto = new QuoteResDto();

        quoteResDto.setId(quote.getId());
        quoteResDto.setClientAge(quote.getClientAge());
        quoteResDto.setBasePremium(quote.getBasePremium());
        quoteResDto.setFinalPremium(quote.getFinalPremium());

        return quoteResDto;
    }

    public List<QuoteResDto> getAllQuotes(){
        List<Quote> quotes = quoteRepo.findAll();
        List<QuoteResDto> dtos = new ArrayList<>();

        for(Quote quote : quotes){
            QuoteResDto quoteResDto = new QuoteResDto();
            quoteResDto.setId(quote.getId());
            quoteResDto.setClientAge(quote.getClientAge());
            quoteResDto.setCoverageAmount(quote.getCoverageAmount());
            quoteResDto.setBasePremium(quote.getBasePremium());
            quoteResDto.setFinalPremium(quote.getFinalPremium());
            dtos.add(quoteResDto);
        }
        return dtos;
    }
    //Method for calculating premium
    public Double calPremium(int clientAge, double coverageAmount) {
        //base premium calculated on 1% of coverage amount
        double basePremium = coverageAmount * 0.01;

        //10% discount if age is less than 30
        if(clientAge < 30){
            basePremium -= basePremium * 0.10;
        }

        //5% surcharge if coverage amount is greater than 5 lakhs
        if(coverageAmount > 500000){
            basePremium += basePremium * 0.05;
        }

        //final premium
        double finalPremium = basePremium;

        return finalPremium;
    }

    public String updateQuote(Long id, QuoteReqDto quoteReqDto){
        Quote quote = quoteRepo.findById(id).orElseThrow(()-> new QuoteNotFoundException("Quote with id "+ id + " not found"));

        quote.setId(id);
        quote.setClientAge(quoteReqDto.getClientAge());
        quote.setCoverageAmount(quote.getCoverageAmount());

        Double basePremium = calPremium(quote.getClientAge(), quote.getCoverageAmount());
        Double finalPremium = basePremium;

        quote.setBasePremium(basePremium);
        quote.setFinalPremium(finalPremium);
        quote = quoteRepo.save(quote);
        return "Insurance Quote " + quote.getId() + " has been updated.";
    }
    public String removeQuote(Long id){
        Quote quote = quoteRepo.findById(id).orElseThrow(()-> new QuoteNotFoundException("Quote with id " + id + " not found."));
        quoteRepo.deleteById(id);
        return "Quote " + quote.getId() + " is successfully deleted!";
    }
}
