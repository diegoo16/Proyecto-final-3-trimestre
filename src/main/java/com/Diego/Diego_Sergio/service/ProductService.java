package com.Diego.Diego_Sergio.service;

import com.Diego.Diego_Sergio.model.Product;
import com.Diego.Diego_Sergio.repository.ProductRepository;

import java.util.List;

public class ProductService {

    private ProductRepository repository =
            new ProductRepository();

    public void addProduct(Product p){
        repository.create(p);
    }

    public List<Product> getAllProducts(){
        return repository.findAll();
    }

    public void updateProduct(Product p){
        repository.update(p);
    }

    public void deleteProduct(int id){
        repository.delete(id);
    }
}