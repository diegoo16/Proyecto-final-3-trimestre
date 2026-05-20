package com.Diego.Diego_Sergio.service;

import com.Diego.Diego_Sergio.model.Order;
import com.Diego.Diego_Sergio.repository.OrderRepository;

import java.util.List;

public class OrderService {

    private OrderRepository repository =
            new OrderRepository();

    public void addOrder(Order o){
        repository.create(o);
    }

    public List<Order> getAllOrders(){
        return repository.findAll();
    }

    public void updateOrder(Order o){
        repository.update(o);
    }

    public void deleteOrder(int id){
        repository.delete(id);
    }
}