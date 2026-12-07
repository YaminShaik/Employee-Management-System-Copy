package com.ems;

import java.util.Scanner;

public class Test {

    public static void main(String[] args) {

        Scanner obj = new Scanner(System.in);

        EmployeeService service = new EmployeeService();

        while (true) {

            System.out.println("************************************");
            System.out.println(" Welcome to Employee Management System ");
            System.out.println("************************************");

            System.out.println("1. Create Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Calculate Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.println("Enter your choice:");

            int choice = obj.nextInt();

            switch (choice) {

            case 1:

                System.out.println("Enter Employee ID:");
                int emp_id = obj.nextInt();

                System.out.println("Enter Employee Name:");
                String emp_name = obj.next();

                System.out.println("Enter Employee Type (FullTime/PartTime):");
                String emp_type = obj.next();

                double amount1 = 0;
                int amount2 = 0;

                if (emp_type.equalsIgnoreCase("FullTime")) {

                    System.out.println("Enter Monthly Salary:");
                    amount1 = obj.nextDouble();

                } else if (emp_type.equalsIgnoreCase("PartTime")) {

                    System.out.println("Enter Hourly Rate:");
                    amount1 = obj.nextDouble();

                    System.out.println("Enter Hours Worked:");
                    amount2 = obj.nextInt();

                }

                service.createEmployee(
                        emp_id, emp_name, emp_type, amount1, amount2);

                break;

            case 2:

                service.viewEmployees();

                break;

            case 3:

                System.out.println("Enter Employee ID:");
                emp_id = obj.nextInt();

                service.searchEmployee(emp_id);

                break;

            case 4:

                System.out.println("Enter Employee ID:");
                emp_id = obj.nextInt();

                service.calculateSalary(emp_id);

                break;

            case 5:

                System.out.println("Enter Employee ID:");
                emp_id = obj.nextInt();

                service.deleteEmployee(emp_id);

                break;

            case 6:

                System.out.println("Thank you for using EMS");
                obj.close();
                return;

            default:

                System.out.println("Please Enter Valid Number");

            }
        }
    }
}
