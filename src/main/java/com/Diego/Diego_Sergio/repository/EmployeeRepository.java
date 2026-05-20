package com.Diego.Diego_Sergio.repository;

import com.Diego.Diego_Sergio.model.Employee;
import com.Diego.Diego_Sergio.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository implements CrudRepository<Employee> {

    @Override
    public void create(Employee e) {

        String sql =
                "INSERT INTO empleados(nombre,cargo,salario) VALUES(?,?,?)";

        try(Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1,e.getName());
            ps.setString(2,e.getRole());
            ps.setDouble(3,e.getSalary());

            ps.executeUpdate();

            System.out.println("Employee created");

        } catch(Exception ex){
            System.out.println(ex.getMessage());
        }
    }

    @Override
    public Employee findById(int id){ return null; }

    @Override
    public List<Employee> findAll(){ return new ArrayList<>(); }

    @Override
    public void update(Employee e){}

    @Override
    public void delete(int id){}
}