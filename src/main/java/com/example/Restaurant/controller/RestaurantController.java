package com.example.Restaurant.controller;


import com.example.Restaurant.entity.Menu;
import com.example.Restaurant.entity.Order;
import com.example.Restaurant.service.RestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest")
public class RestaurantController {

    @Autowired
    RestService restService;

    @PostMapping("/add")
    public String addMenu(@RequestBody Menu menu){
        restService.addMenu(menu);
        return "Added";
    }

    @GetMapping("/getAll")
    public List<Menu> getAll(){
        return restService.getAll();
    }

    @PostMapping("/order")
    public String orders(@RequestBody Order order){
        return restService.orders(order);
    }

    @GetMapping("/getBill/{table}")
    public String getBill(@PathVariable int table){
        return restService.getBill(table);
    }
    @PutMapping("/extraOrder")
    public String addExtraOrder(@RequestBody Order order){
        return restService.addExtraOrder(order);
    }


}
