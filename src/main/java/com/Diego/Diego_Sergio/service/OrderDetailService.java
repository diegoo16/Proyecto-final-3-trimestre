package com.Diego.Diego_Sergio.service;

import com.Diego.Diego_Sergio.model.OrderDetail;
import com.Diego.Diego_Sergio.repository.OrderDetailRepository;

import java.util.List;

public class OrderDetailService {

    private OrderDetailRepository repository =
            new OrderDetailRepository();

    public void addOrderDetail(OrderDetail od){
        repository.create(od);
    }

    public List<OrderDetail> getAllOrderDetails(){
        return repository.findAll();
    }

    public void updateOrderDetail(OrderDetail od){
        repository.update(od);
    }

    public void deleteOrderDetail(int id){
        repository.delete(id);
    }
}