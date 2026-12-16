package com.pluralsight.sneakersdrop.controllers;

import com.pluralsight.sneakersdrop.models.Brand;
import com.pluralsight.sneakersdrop.models.Headquarters;
import com.pluralsight.sneakersdrop.service.BrandService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;



@RestController
@RequestMapping("/brands")
public class BrandController {
    private final BrandService brandService;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @GetMapping
    public List<Brand> getAll(){
        return brandService.getAll();
    }
}

