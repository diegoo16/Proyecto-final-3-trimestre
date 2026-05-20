package com.Diego.Diego_Sergio.repository;

import com.Diego.Diego_Sergio.model.Customer;
import com.Diego.Diego_Sergio.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepository implements
        CrudRepository<Customer> {

    @Override
    public void create(Customer c) {

        String sql =
                "INSERT INTO clientes(nombre,telefono,email) VALUES(?,?,?)";

        try(Connection con =
                    DatabaseConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(sql)) {

            ps.setString(1,c.getName());
            ps.setString(2,c.getPhone());
            ps.setString(3,c.getEmail());

            ps.executeUpdate();

        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Customer findById(int id) {
        return null;
    }

    @Override
    public List<Customer> findAll() {
        return new ArrayList<>();
    }

    @Override
    public void update(Customer c) {}

    @Override
    public void delete(int id) {}
}
