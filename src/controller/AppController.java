package controller;

import model.Employee;
import model.Role;
import view.AppView;
import view.EmployeeView;

public class AppController {
    private AppView appView;
    private LoginController loginController;
    private ManagerController managerController;
    private EmployeeController employeeController;

    public AppController (AppView appView, LoginController loginController, ManagerController managerController, EmployeeController employeeController) {
        this.appView = appView;
        this.loginController = loginController;
        this.managerController = managerController;
        this.employeeController = employeeController;
    }

    public void startApp () {
        boolean exit = false;

        while (!exit) {
            int choice = appView.showMainMenu();
            switch (choice) {
                case 1:
                    Employee user = loginController.processLogin();
                    if (user != null && user.getRole() == Role.MANAGER) {
                        handleManagerMenu(user.getEmployeeID());
                    } else if (user != null) {
                        handleUserMenu(user.getEmployeeID());
                    }
                    break;
                case 2:
                    appView.displayMessage("Exiting ThiranX. Goodbye!");
                    exit = true;
                    break;
                default:
                    appView.displayMessage("Invalid choice. Please try again.");
            }
        }
    }

    private void handleUserMenu (int employeeID) {
        employeeController.startEmployeeSession(employeeID);
    }

    private void handleManagerMenu(int managerID) {
        managerController.startManagerSession(managerID);
    }
}
