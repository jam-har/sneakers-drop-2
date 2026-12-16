package com.pluralsight.sneakersdrop.service;

import com.pluralsight.sneakersdrop.models.Catalog;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CatalogService {
    private final SneakerService sneakerService;
    private final BrandService brandService;

    public CatalogService(SneakerService sneakerService, BrandService brandService) {
        this.sneakerService = sneakerService;
        this.brandService = brandService;
    }

    public Catalog getCatalog(){
        Catalog catalog = new Catalog(sneakerService.getAll(), brandService.getAll());
        return catalog;
    }
}
