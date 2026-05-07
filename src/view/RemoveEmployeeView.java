package view;

import model.Employee;

import java.util.Scanner;

public class RemoveEmployeeView {
    private Scanner sc=new Scanner(System.in);
    public Employee getRemoveEmployeeForm(){
        Employee employee=new Employee();
        System.out.println("\n ==== Employee Remove Form ====");

        System.out.println("Enter Name: ");
        employee.setName(sc.nextLine());

        System.out.println("Enter Email: ");
        employee.setEmail(sc.nextLine());

        return employee;
    }
}
