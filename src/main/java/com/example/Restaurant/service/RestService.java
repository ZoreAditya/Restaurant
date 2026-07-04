package com.example.Restaurant.service;

import com.example.Restaurant.entity.Menu;
import com.example.Restaurant.entity.Order;
import com.example.Restaurant.repo.RestRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestService {

    @Autowired
    RestRepo restRepo;

    public String addMenu(Menu menu){
        return restRepo.addMenu(menu);
    }

    public List<Menu> getAll() {
        return restRepo.getAll();
    }

    public String orders(Order order) {
        return restRepo.orders(order);
    }

    public String getBill(int table) {
        return restRepo.getBill(table);
    }

    public String addExtraOrder(Order order) {
        return restRepo.addExtraOrder(order);

    }
}
