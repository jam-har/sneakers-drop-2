package com.pluralsight.sneakersdrop.controllers;

import com.pluralsight.sneakersdrop.models.Catalog;
import com.pluralsight.sneakersdrop.service.CatalogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/catalog")
public class CatalogController {
    private final CatalogService catalogService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    public Catalog getCatalog(){
        return catalogService.getCatalog();
    }
}
