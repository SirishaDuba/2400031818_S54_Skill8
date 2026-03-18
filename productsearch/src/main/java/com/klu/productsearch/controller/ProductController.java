package com.klu.productsearch.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.productsearch.entity.Product;
import com.klu.productsearch.repository.ProductRepository;
import com.klu.productsearch.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
	 @Autowired
	    private ProductService service;

	    @Autowired
	    private ProductRepository repo;

	    
	    @PostMapping("/add")
	    public String addProduct(Product product) {
	        repo.save(product);
	        return "Product Added Successfully";
	    }

	    // Category search
	    @GetMapping("/category/{category}")
	    public List<Product> getByCategory(@PathVariable String category) {
	        return service.getByCategory(category);
	    }

	    // Price range filter
	    @GetMapping("/filter")
	    public List<Product> getByPriceRange(@RequestParam double min,
	                                         @RequestParam double max) {
	        return service.getByPriceRange(min, max);
	    }

	    // Sorted products
	    @GetMapping("/sorted")
	    public List<Product> getSortedProducts() {
	        return service.getSortedProducts();
	    }

	    // Expensive products
	    @GetMapping("/expensive/{price}")
	    public List<Product> getExpensiveProducts(@PathVariable double price) {
	        return service.getExpensiveProducts(price);
	    }

}
