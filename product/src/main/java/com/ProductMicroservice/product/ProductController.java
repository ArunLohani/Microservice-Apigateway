package com.ProductMicroservice.product;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {

    @GetMapping()
    public String getProductMicroservice(){
        return "Welcome to Product Microservice";
    }

    @GetMapping("/{id}")
    public String getProductWithId(@PathVariable int id){

        return "Fetched Product with id : "+id;

    }


}
