package controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import entity.Product;
import service.ProductService;

@RestController
@RequestMapping("/hql")
public class ProductController {

    @Autowired
    private ProductService service;

    // Sort products by price ascending
    @GetMapping("/priceasc")
    public List<Product> getPriceAscending() {
        return service.sortPriceAsc();
    }

    // Sort products by price descending
    @GetMapping("/pricedesc")
    public List<Product> getPriceDescending() {
        return service.sortPriceDesc();
    }

    // Sort products by quantity (highest first)
    @GetMapping("/quantity")
    public List<Product> getQuantitySorted() {
        return service.sortQuantity();
    }

    // Pagination - first 3 products
    @GetMapping("/first3")
    public List<Product> getFirstThree() {
        return service.firstThree();
    }

    // Pagination - next 3 products
    @GetMapping("/next3")
    public List<Product> getNextThree() {
        return service.firstThree();
    }

}