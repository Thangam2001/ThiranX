package view;

import model.Employee;
import model.Role;

import java.util.List;
import java.util.Scanner;

public class RegisterView {

    private final Scanner sc=new Scanner(System.in);

    public Employee getRegistrationForm(){
        Employee employee=new Employee();
        System.out.println("\n==New Employee Registration==");

        System.out.println("Enter Name: ");
        employee.setName(sc.nextLine());

        System.out.println("Enter Email: ");
        employee.setEmail(sc.nextLine());

        System.out.println("Enter Password: ");
        employee.setPassword(sc.nextLine());

        System.out.println("Enter Date Of Birth: ");
        employee.setDob(sc.nextLine());

        System.out.println("Enter Mobile Number: ");
        employee.setMobileNo(sc.nextLine());

        System.out.println("Enter Role: ");
        String role=sc.nextLine();

        if(role.equalsIgnoreCase("employee"))
            employee.setRole(Role.EMPLOYEE);
        else
            employee.setRole(Role.MANAGER);

        return employee;
    }

    public boolean shouldTryAgain(){
        System.out.println("If you try again registration process. press (Y) else press (N)");
        String choice=sc.next();
        sc.nextLine();
        return choice.equalsIgnoreCase("y");
    }

    public void displayMessage(String message){
        System.out.println(message);
    }

    public void userDetails(List<Employee> employeeList){
        for(Employee employee1: employeeList){
            System.out.println("Employee Details");
            System.out.println("EmployeeID: "+employee1.getEmployeeID());
            System.out.println("EmployeeName: "+employee1.getName());
            System.out.println("Email: "+employee1.getEmail());
            System.out.println("DOB: "+employee1.getDob());
            System.out.println("Role: "+employee1.getRole());
            System.out.println("MobileNo: "+employee1.getMobileNo());
            System.out.println("ReportingTo: "+employee1.getReportingTo());
        }
    }
}
