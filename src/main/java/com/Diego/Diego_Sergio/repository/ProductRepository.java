package com.Diego.Diego_Sergio.repository;

import com.Diego.Diego_Sergio.model.Product;
import com.Diego.Diego_Sergio.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository implements CrudRepository<Product> {

    @Override
    public void create(Product p) {

        String sql =
                "INSERT INTO productos(nombre,precio,categoria,stock) VALUES(?,?,?,?)";

        try(Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1,p.getName());
            ps.setDouble(2,p.getPrice());
            ps.setString(3,p.getCategory());
            ps.setInt(4,p.getStock());

            ps.executeUpdate();

            System.out.println("Product created");

        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Product findById(int id){ return null; }

    @Override
    public List<Product> findAll(){ return new ArrayList<>(); }

    @Override
    public void update(Product p){}

    @Override
    public void delete(int id){}
}