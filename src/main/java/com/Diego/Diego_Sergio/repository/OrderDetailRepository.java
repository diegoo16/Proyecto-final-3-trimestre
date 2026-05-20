package com.Diego.Diego_Sergio.repository;

import com.Diego.Diego_Sergio.model.OrderDetail;
import com.Diego.Diego_Sergio.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDetailRepository
        implements CrudRepository<OrderDetail> {

    @Override
    public void create(OrderDetail od) {

        String sql =
                "INSERT INTO detalle_pedido(id_pedido,id_producto,cantidad,subtotal) VALUES(?,?,?,?)";

        try(Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1,od.getOrderId());
            ps.setInt(2,od.getProductId());
            ps.setInt(3,od.getQuantity());
            ps.setDouble(4,od.getSubtotal());

            ps.executeUpdate();

            System.out.println("Order detail created");

        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public OrderDetail findById(int id){ return null; }

    @Override
    public List<OrderDetail> findAll(){ return new ArrayList<>(); }

    @Override
    public void update(OrderDetail od){}

    @Override
    public void delete(int id){}
}