import controller.*;
import db.DatabaseInitializer;
import repository.*;
import service.*;
import view.*;

public class ThiranX {

    static void main () {
        ThiranX app = new ThiranX();
        app.setupAndStart();
    }

    private void setupAndStart () {
        // 0. Initialize Database
        DatabaseInitializer.initializeDefaultAdmin();

        // 1. Initialize Repositories
        RegisterRepository registerRepo = new RegisterRepository();
        LoginRepository loginRepo = new LoginRepository();
        ManagerRepository managerRepo = new ManagerRepository();
        EmployeeRepository employeeRepo = new EmployeeRepository();

        // 2. Initialize Services
        RegisterService registerService = new RegisterService(registerRepo);
        LoginService loginService = new LoginService(loginRepo);
        ManagerService managerService = new ManagerService(managerRepo);
        EmployeeService employeeService = new EmployeeService(employeeRepo);

        // 3. Initialize Views
        AppView appView = new AppView();
        RegisterView registerView = new RegisterView();
        LoginView loginView = new LoginView();
        EmployeeView employeeView = new EmployeeView();
        ManagerView managerView = new ManagerView();
        TaskView taskView = new TaskView();
        RemoveEmployeeView removeEmployeeView = new RemoveEmployeeView();

        // 4. Initialize Controllers
        RegisterController registerController = new RegisterController(registerView, registerService, registerRepo);
        LoginController loginController = new LoginController(loginView, loginService);
        ManagerController managerController = new ManagerController(registerController, managerService, managerView, removeEmployeeView, taskView);
        EmployeeController employeeController = new EmployeeController(employeeService, employeeView);
        AppController appController = new AppController(appView, loginController, managerController, employeeController);

        // 5. Run Application
        appController.startApp();
    }
}