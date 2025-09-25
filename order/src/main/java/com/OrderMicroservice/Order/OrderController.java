package com.OrderMicroservice.Order;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/orders")

public class OrderController {



    @GetMapping()
    public String getOrderMicroservice(){
        return "Welcome to Order Microservice";
    }

    @GetMapping("/{id}")
    public String getOrderWithId(@PathVariable int id){

        return "Fetched Order with id : "+id;

    }


}
