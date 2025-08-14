package com.example.springmvcdemo1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/product") // prefix chung cho toàn bộ method
public class ProductController {

    @GetMapping
    public String listProducts() {
        return "product";
    }

    @GetMapping("/detail")
    public String productDetail() {
        return "product-detail";
    }
}
