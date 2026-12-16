package com.pluralsight.sneakersdrop.controllers;

import com.pluralsight.sneakersdrop.models.Sneaker;
import com.pluralsight.sneakersdrop.service.SneakerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/sneakers")
public class SneakerController {
    private final SneakerService sneakerService;

    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    @GetMapping
    public List<Sneaker> getAll(){
        return sneakerService.getAll();
    }
}
