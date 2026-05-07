package view;

import model.Login;

import java.util.Scanner;

public class LoginView {
    private Scanner sc =new Scanner(System.in);
    public Login getLoginForm(){
        Login login =new Login();
        System.out.println("\n ==== Login Form ====");

        System.out.println("Enter Email: ");
        login.setEmail(sc.nextLine());

        System.out.println("Enter Password: ");
        login.setPassword(sc.nextLine());

        return login;
    }

    public void displayMessage (String message) {
        System.out.println(message);
    }

    public boolean shouldTryAgain() {
        System.out.print("Try again? (Y/N): ");
        String choice = sc.nextLine();
        return choice.equalsIgnoreCase("y");
    }
}
