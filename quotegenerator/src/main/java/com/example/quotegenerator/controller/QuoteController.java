package com.example.quotegenerator.controller;

import com.example.quotegenerator.model.Quote;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="http://localhost:3000")
public class QuoteController {

    List<Quote> quotes = List.of(

        new Quote("Stay hungry stay foolish",
                "Steve Jobs"),

        new Quote("Believe in yourself",
                "Theodore Roosevelt"),

        new Quote("Dream big",
                "Norman Vaughan")
    );

    @GetMapping("/quote")
    public Quote getQuote(){

        Random random=new Random();

        return quotes.get(
            random.nextInt(quotes.size())
        );
    }
}