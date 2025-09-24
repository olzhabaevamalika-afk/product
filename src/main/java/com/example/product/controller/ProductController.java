package com.example.product.controller;

import com.example.product.model.Item;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ProductController {

    private List<Item> products = new ArrayList<>();

    public ProductController() {
        products.add(new Item(1L, "Mac Book Pro", "8 GB RAM 255 GB SSD Intel Core 17", 1200.00));
        products.add(new Item(2L, "Mac Book Pro", "16 GB RAM 500 GB SSD Intel Core 17", 1499.99));
        products.add(new Item(3L, "ASUS", "16 GB RAM 500 GB SSD Intel Core 17", 1299.99));
        products.add(new Item(4L, "HP", "8 GB RAM 255 GB SSD Intel Core 17 ", 999.99));
        products.add(new Item(5L, "ASUS", "16 GB RAM 500 GB SSD Intel Core 17", 1299.99));
        products.add(new Item(6L, "ASUS", "16 GB RAM 500 GB SSD Intel Core 17", 1299.99));
    }

    @GetMapping("/")
    public String showProducts(Model model) {
        model.addAttribute("products", products);
        return "index";
    }
}
