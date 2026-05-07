package view;

import model.Employee;

import java.util.List;
import java.util.Scanner;

public class ManagerView {
    private Scanner sc = new Scanner(System.in);

    public int getMenuChoice() {
        System.out.println("""
                \n ==== Welcome to Manager Dashboard =====
                1. Add Employee
                2. View your Employees
                3. Remove Employee
                4. Task Assign
                5. View task Status
                6. Set Priority
                7. Generate report
                8. Logout""");
        System.out.print("Please select an option: ");
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void showEmployeeList (List<Employee> employeeList) {
        System.out.println("\n==== My Employees List ====");
        for(Employee employee:employeeList){
            System.out.println();
            System.out.println("EmployeeID: "+employee.getEmployeeID());
            System.out.println("Employee Name: "+employee.getName());
            System.out.println("Employee Email: "+employee.getEmail());
            System.out.println("Employee DOB: "+ employee.getDob());
            System.out.println("Employee Mobile Number: "+employee.getMobileNo());
        }
    }

}
