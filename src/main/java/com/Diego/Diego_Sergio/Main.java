import com.Diego.Diego_Sergio.controller.CustomerController;
import com.Diego.Diego_Sergio.controller.EmployeeController;
import com.Diego.Diego_Sergio.controller.ProductController;
import com.Diego.Diego_Sergio.controller.OrderController;
import com.Diego.Diego_Sergio.controller.OrderDetailController;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CustomerController customer =
                new CustomerController();

        EmployeeController employee =
                new EmployeeController();

        ProductController product =
                new ProductController();

        OrderController order =
                new OrderController();

        OrderDetailController orderDetail =
                new OrderDetailController();

        int option;

        do {

            System.out.println("\n===== BurgerCRM =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Employee");
            System.out.println("3. Add Product");
            System.out.println("4. Add Order");
            System.out.println("5. Add Order Detail");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            option = sc.nextInt();
            sc.nextLine();

            switch (option) {

                case 1:
                    customer.createCustomer();
                    break;

                case 2:
                    employee.createEmployee();
                    break;

                case 3:
                    product.createProduct();
                    break;

                case 4:
                    order.createOrder();
                    break;

                case 5:
                    orderDetail.createOrderDetail();
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option");
            }

        } while (option != 6);
    }
}