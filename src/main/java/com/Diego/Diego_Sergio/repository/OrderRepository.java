package com.Diego.Diego_Sergio.repository;

import com.Diego.Diego_Sergio.model.Order;
import com.Diego.Diego_Sergio.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderRepository implements CrudRepository<Order> {

    @Override
    public void create(Order o) {

        String sql =
                "INSERT INTO pedidos(fecha,id_cliente,id_empleado,total) VALUES(?,?,?,?)";

        try(Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setTimestamp(1,
                    Timestamp.valueOf(o.getDate()));
            ps.setInt(2,o.getCustomerId());
            ps.setInt(3,o.getEmployeeId());
            ps.setDouble(4,o.getTotal());

            ps.executeUpdate();

            System.out.println("Order created");

        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Order findById(int id){ return null; }

    @Override
    public List<Order> findAll(){ return new ArrayList<>(); }

    @Override
    public void update(Order o){}

    @Override
    public void delete(int id){}
}