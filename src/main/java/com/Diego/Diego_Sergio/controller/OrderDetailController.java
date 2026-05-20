package com.Diego.Diego_Sergio.controller;

import com.Diego.Diego_Sergio.model.OrderDetail;
import com.Diego.Diego_Sergio.service.OrderDetailService;

import java.util.Scanner;

public class OrderDetailController {

    private Scanner sc = new Scanner(System.in);

    private OrderDetailService service =
            new OrderDetailService();

    public void createOrderDetail(){

        System.out.print("Order ID: ");
        int orderId = sc.nextInt();

        System.out.print("Product ID: ");
        int productId = sc.nextInt();

        System.out.print("Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Subtotal: ");
        double subtotal = sc.nextDouble();
        sc.nextLine();

        OrderDetail od =
                new OrderDetail(
                        0,
                        orderId,
                        productId,
                        quantity,
                        subtotal
                );

        service.addOrderDetail(od);

        System.out.println("Order detail created");
    }
}