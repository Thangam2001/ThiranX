package controller;

import exception.RegistrationException;
import model.Employee;
import repository.RegisterRepository;
import service.RegisterService;
import view.RegisterView;

public class RegisterController {
    private RegisterView registerView;
    private RegisterRepository registerRepository;
    private RegisterService registerService;

    public RegisterController (RegisterView registerView, RegisterService registerService, RegisterRepository registerRepository) {
        this.registerView = registerView;
        this.registerService = registerService;
        this.registerRepository = registerRepository;
    }

    public void processRegistration (int managerID) {
        boolean isRegistered = false;

        while (!isRegistered) {
            Employee newEmployee = registerView.getRegistrationForm();
            try {
                newEmployee.setReportingTo(managerID);
                registerService.isValidRegistration(newEmployee);
                boolean isSaved = registerService.processRegistration(newEmployee);
                if (isSaved) {
                    registerView.displayMessage("Success: Employee registered successfully. Employee name is " + newEmployee.getName());
                    isRegistered=true;
                } else {
                    registerView.displayMessage("Error: Database error while saving.");
                    break;
                }
            } catch (RegistrationException e) {
                registerView.displayMessage("Registration Failed: " + e.getMessage());

                if(!registerView.shouldTryAgain()){
                    break;
                }
            }
        }
    }
}
