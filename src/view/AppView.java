package view;

import java.util.Scanner;

public class AppView {
    private Scanner sc=new Scanner(System.in);
    public int showMainMenu(){
        System.out.println("""
                \n====WELCOME TO THIRANX ====
                1. Login
                2. Exit""");
        System.out.println("Please select an option: ");
        while(!sc.hasNextInt()){
            System.out.println("Invalid input. Enter a number (1-2): ");
            sc.next();
        }
        return sc.nextInt();
    }

    public void displayMessage(String message){
        System.out.println(message);
    }
}
