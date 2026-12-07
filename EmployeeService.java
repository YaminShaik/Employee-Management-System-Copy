package com.ems;

import java.util.LinkedHashMap;

public class EmployeeService {

    LinkedHashMap<Integer, Employee> employees;

    public EmployeeService() {
        employees = new LinkedHashMap<>();
    }

    // Create Employee
    public void createEmployee(int emp_id, String emp_name,
                               String emp_type, double amount1,
                               int amount2) {

        if (employees.containsKey(emp_id)) {
            System.out.println("Employee ID already exists.....");
        } else {

            Employee emp = null;

            if (emp_type.equalsIgnoreCase("FullTime")) {

                emp = new FullTimeEmployee(
                        emp_id, emp_name, amount1);

            } else if (emp_type.equalsIgnoreCase("PartTime")) {

                emp = new PartTimeEmployee(
                        emp_id, emp_name, amount1, amount2);

            } else {
                System.out.println("Invalid Employee Type.....");
                return;
            }

            employees.put(emp_id, emp);

            System.out.println("Employee created Successfully...");
        }
    }
    public void viewEmployees() {

        for (Employee employee : employees.values()) {
            System.out.println(employee);
        }
    }

    // Search Employee
    public void searchEmployee(int emp_id) {

        if (employees.containsKey(emp_id)) {

            Employee emp = employees.get(emp_id);
            System.out.println(emp);

        } else {

            try {
                throw new InvalidEmployeeException();

            } catch (InvalidEmployeeException e) {

                System.out.println("Employee ID not found");
            }
        }
    }
    public void calculateSalary(int emp_id) {

        if (employees.containsKey(emp_id)) {

            Employee emp = employees.get(emp_id);

            System.out.println("Employee Salary: "
                    + emp.calculateSalary());

        } else {

            try {
                throw new InvalidEmployeeException();

            } catch (InvalidEmployeeException e) {

                System.out.println("Employee ID not found");
            }
        }
    }

    public void deleteEmployee(int emp_id) {

        if (employees.containsKey(emp_id)) {

            employees.remove(emp_id);

            System.out.println("Employee deleted Successfully.....");

        } else {

            try {
                throw new InvalidEmployeeException();

            } catch (InvalidEmployeeException e) {

                System.out.println("Employee ID not found");
            }
        }
    }
}
