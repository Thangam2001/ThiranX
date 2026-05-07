package controller;

import exception.LoginException;
import model.Employee;
import model.Login;
import repository.LoginRepository;
import service.LoginService;
import view.LoginView;

public class LoginController {
    private LoginView loginView;
    private LoginService loginService;

    public LoginController (LoginView loginView, LoginService loginService) {
        this.loginView = loginView;
        this.loginService = loginService;
    }

    public Employee processLogin () {
        while (true) {
            Login credentials = loginView.getLoginForm();
            try {
                Employee loggedInUser = loginService.validateLogin(credentials.getEmail(),credentials.getPassword());
                loginView.displayMessage("Welcome back, " + loggedInUser.getName() + " (" + loggedInUser.getRole() + ")");
                return loggedInUser;
            } catch (LoginException e) {
                loginView.displayMessage("Error: " + e.getMessage());
                if (!loginView.shouldTryAgain())
                    return null;
            }
        }
    }
}
