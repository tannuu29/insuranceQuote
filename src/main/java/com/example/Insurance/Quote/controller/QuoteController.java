package com.example.Insurance.Quote.controller;

import com.example.Insurance.Quote.dto.QuoteReqDto;
import com.example.Insurance.Quote.dto.QuoteResDto;
import com.example.Insurance.Quote.service.QuoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/insurance-quotes")
public class QuoteController {
    @Autowired
    private QuoteService quoteService;

    @GetMapping("/hello")
    public ResponseEntity<String> hello(){
        return ResponseEntity.ok("hello");
    }
    @GetMapping("/{id}")
    public ResponseEntity<QuoteResDto> getQuote(@PathVariable Long id){
        return ResponseEntity.ok(quoteService.getQuote(id));
    }

    @GetMapping("/all")
    public ResponseEntity<List<QuoteResDto>> getAllQuotes(){
        return ResponseEntity.ok(quoteService.getAllQuotes());
    }

    @PostMapping("/add")
    public ResponseEntity<String> saveQuote(@RequestBody QuoteReqDto quoteReqDto){
        return new ResponseEntity<>(quoteService.saveQuote(quoteReqDto), HttpStatusCode.valueOf(200));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateQuote(@PathVariable Long id, @RequestBody QuoteReqDto quoteReqDto){
        return new ResponseEntity<>(quoteService.updateQuote(id,quoteReqDto), HttpStatusCode.valueOf(200));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> removeQuote(@PathVariable Long id){
        return new ResponseEntity<>(quoteService.removeQuote(id),HttpStatusCode.valueOf(200));
    }
}
