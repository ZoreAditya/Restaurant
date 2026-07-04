package com.example.Restaurant.repo;

import com.example.Restaurant.entity.Menu;
import com.example.Restaurant.entity.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository

public class RestRepo {

    Map<String,Menu> map=new HashMap<>();
    Map<Integer,List<Menu>> map2=new HashMap<>();

    public String addMenu(Menu menu){
        if(map.containsKey(menu.getDish())){
            return "Dish Already exists";
        }
        map.put(menu.getDish(),menu);
        return "Added";
    }

    public List<Menu> getAll() {
        List<Menu> list=new ArrayList<>();
        for(Map.Entry<String,Menu> mp:map.entrySet()){
            list.add(mp.getValue());
        }
        return list;
    }

    public String orders(Order order) {


            if (!map.containsKey(order.getMenu().getDish())) {
                return "Dish not available";
            }

            Menu menuItem = map.get(order.getMenu().getDish());

            if (map2.containsKey(order.getTableNo())) {
                List<Menu> menuList = map2.get(order.getTableNo());
                menuList.add(menuItem);
            } else {
                List<Menu> menuList = new ArrayList<>();
                menuList.add(menuItem);
                map2.put(order.getTableNo(), menuList);
            }

            return "Order Placed";

    }

    public String getBill(int table) {

            if(!map2.containsKey(table)){
                return "No orders for Table " + table;
            }

            double bill = 0;
            List<Menu> menu = map2.get(table);
            for(Menu m : menu){
                bill += m.getPrice();
            }
            return "Table No : " + table + " Bill : " + bill;

    }

    public String addExtraOrder(Order order){

        if(!map2.containsKey(order.getTableNo())){
            return "Table not found";
        }

        if(!map.containsKey(order.getMenu().getDish())){
            return "Dish not available";
        }

        Menu menu = map.get(order.getMenu().getDish());

        List<Menu> list = map2.get(order.getTableNo());
        list.add(menu);

        return "Extra order added";
    }
}
