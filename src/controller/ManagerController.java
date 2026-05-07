package controller;

import exception.AddTaskException;
import exception.RegistrationException;
import model.Employee;
import model.Task;
import service.ManagerService;
import view.ManagerView;
import view.RemoveEmployeeView;
import view.TaskView;

import java.util.List;
import java.util.Map;

public class ManagerController {
    private RemoveEmployeeView removeEmployeeView;
    private RegisterController registerController;
    private ManagerService managerService;
    private ManagerView managerView;
    private TaskView taskView;

    public ManagerController(RegisterController registerController, ManagerService managerService, ManagerView managerView,RemoveEmployeeView removeEmployeeView, TaskView taskView) {
        this.registerController = registerController;
        this.managerService = managerService;
        this.managerView = managerView;
        this.removeEmployeeView = removeEmployeeView;
        this.taskView = taskView;
    }

    public void startManagerSession(int managerID) {
        boolean logout = false;
        while (!logout) {
            int choice = managerView.getMenuChoice();
            try {
                switch (choice) {
                    case 1 -> handleAddEmployee(managerID);
                    case 2 -> handleViewAllEmployees(managerID);
                    case 3 -> handleRemoveEmployee();
                    case 4 -> handleAddTask(managerID);
                    case 5 -> handleViewTaskStatus(managerID);
                    case 6 -> handleSetTaskPriority(managerID);
                    case 7 -> handleGenerateReport(managerID);
                    case 8 -> {
                        managerView.displayMessage("Logging out from Manager Dashboard...");
                        logout = true;
                    }
                    default -> managerView.displayMessage("Invalid choice. Please try again.");
                }
            } catch (RegistrationException | AddTaskException e) {
                managerView.displayMessage("Error: " + e.getMessage());
            }
        }
    }

    public void handleAddEmployee(int managerID) {
        registerController.processRegistration(managerID);
    }

    public void handleViewAllEmployees (int managerID) {
        List<Employee> employeeList=managerService.getEmployeesList(managerID);
        if(!employeeList.isEmpty()){
            managerView.showEmployeeList(employeeList);
        }else{
            managerView.displayMessage("No employees found under this manager.");
        }
    }

    public void handleRemoveEmployee () throws RegistrationException {
        Employee employee= removeEmployeeView.getRemoveEmployeeForm();
        boolean isRemove=managerService.removeEmployee(employee);

        if(isRemove){
            managerView.displayMessage("Employee Removed Successfully!");
        }else{
            managerView.displayMessage("Failed to remove Employee!");
        }
    }

    public void handleAddTask (int managerID) throws AddTaskException {
        handleViewAllEmployees(managerID);
        Task newTask=taskView.addTaskMenu();
        newTask.setAssignedBy(managerID);
        managerService.validateTask(newTask);
        boolean addTask=managerService.addTask(newTask);
        if(addTask){
            taskView.displayMessage("Success: Task added successfully!");
        }else{
            taskView.displayMessage("Failed: Database error while adding!");
        }
    }

    public void handleViewTaskStatus (int managerID) {
       Map<String, List<Task>> taskStatus= managerService.viewTaskStatus(managerID);
       taskView.viewTaskStatus(taskStatus);
    }

    public void handleSetTaskPriority (int managerID) {
        handleViewTaskStatus(managerID);
        Task updatePriority=taskView.updatePriorityMenu();

        boolean isUpdated=managerService.updatepriority(updatePriority);
        if(isUpdated){
            taskView.displayMessage("Success: Task Updated successfully!");
        }else{
            taskView.displayMessage("Failed: Database error while Updating!");
        }
    }

    public void handleGenerateReport (int managerID) {
        Map<model.TaskStatus, Integer> summary = managerService.getSummaryReport(managerID);
        taskView.displaySummaryReport(summary, managerID);
    }
}
