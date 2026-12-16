package com.pluralsight.sneakersdrop.controllers;

import com.pluralsight.sneakersdrop.models.Brand;
import com.pluralsight.sneakersdrop.models.Headquarters;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;



@RestController
@RequestMapping("/brands")
public class BrandController {

    @GetMapping
    public List<Brand> getAll(){
        List<Brand> brands = new ArrayList<>();
        brands.add(new Brand(1, "Nike", new Headquarters("Beaverton", "United States")));
        brands.add(new Brand(2, "Lacoste", new Headquarters("Paris", "France")));
        brands.add(new Brand(3, "New Balance", new Headquarters("Boston", "United States")));
        brands.add(new Brand(4, "Fila", new Headquarters("Seoul", "Korea")));


        return brands;
    }
}

