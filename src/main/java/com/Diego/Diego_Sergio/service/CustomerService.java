package com.Diego.Diego_Sergio.service;

import com.Diego.Diego_Sergio.model.Customer;
import com.Diego.Diego_Sergio.repository.CustomerRepository;

import java.util.List;

public class CustomerService {

    private CustomerRepository repository =
            new CustomerRepository();

    public void addCustomer(Customer c){
        repository.create(c);
    }

    public List<Customer> getAllCustomers(){
        return repository.findAll();
    }

    public void updateCustomer(Customer c){
        repository.update(c);
    }

    public void deleteCustomer(int id){
        repository.delete(id);
    }
}