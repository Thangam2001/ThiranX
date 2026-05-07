package controller;

import exception.AddTaskException;
import model.Employee;
import model.Task;
import service.EmployeeService;
import view.EmployeeView;
import view.TaskView;

import java.util.List;

public class EmployeeController {
    private EmployeeView employeeView;
    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService, EmployeeView employeeView) {
        this.employeeService = employeeService;
        this.employeeView = employeeView;
    }

    public void startEmployeeSession(int employeeId) {
        boolean logout = false;
        while (!logout) {
            int choice = employeeView.getMenuChoice();
            try {
                switch (choice) {
                    case 1 -> handleMyTasks(employeeId);
                    case 2 -> handleUpdateTaskStatus(employeeId);
                    case 3 -> handleReassignATask(employeeId);
                    case 4 -> handleViewTaskDetails(employeeId);
                    case 5 -> handleNotifications(employeeId);
                    case 6 -> {
                        employeeView.displayMessage("Logging out from Employee Dashboard...");
                        logout = true;
                    }
                    default -> employeeView.displayMessage("Wrong choice, please try again");
                }
            } catch (Exception e) {
                employeeView.displayMessage(e.getMessage());
            }
        }

    }

    private void handleViewTaskDetails(int employeeId) {
        List<Task> taskList = employeeService.getTaskList(employeeId);
        if(taskList.isEmpty()){
            employeeView.displayMessage("No tasks found");
            return;
        }
        int taskId=employeeView.promptForInt("Enter task ID to view task details: ");

        Task foundTask=null;
        for(Task task:taskList){
            if(task.getTaskID()==taskId){
                foundTask=task;
                break;
            }
        }
        if(foundTask!=null){
            employeeView.displayFullTaskDetails(foundTask,getEmployeeNameById(foundTask.getAssignedBy()));
        }else{
            employeeView.displayMessage("Error: Task ID not found or not assigned to you.");
        }
    }

    private void handleNotifications(int employeeId) {
        List<String> notifications=employeeService.getNotifications(employeeId);
        if(notifications.isEmpty()){
            employeeView.displayMessage("You have no new notifications.");
        }else{
            employeeView.showNotifications(notifications);
            employeeService.clearNotifications(employeeId);
        }
    }

    private void handleReassignATask(int employeeId) {
        List<Task> taskList = employeeService.getTaskList(employeeId);
        if (taskList.isEmpty()) {
            employeeView.displayMessage("No tasks found");
            return;
        }
        employeeView.showTaskList(taskList, getEmployeeNameById(employeeId), this::getEmployeeNameById);
        int taskId = employeeView.promptForInt("Enter Task ID to reassign: ");
        List<Employee> colleagues = employeeService.getColleagues(employeeId);
        employeeView.showEmployeeList(colleagues);
        if (colleagues.isEmpty()) {
            employeeView.displayMessage("No colleagues found");
            return;
        }
        int newOwnerId = employeeView.promptForInt("Enter New Owner(Employee ID): ");

        boolean assigned = employeeService.reassignTask(taskId, newOwnerId, employeeId);
        if (assigned) {
            employeeView.displayMessage("Task #" + taskId + " successfully reassigned!");
        } else {
            employeeView.displayMessage("Task #" + taskId + " failed to reassign!");
        }
    }

    private void handleUpdateTaskStatus(int employeeId) throws AddTaskException {
        List<Task> taskList = employeeService.getTaskList(employeeId);
        if (taskList.isEmpty()) {
            employeeView.displayMessage("No tasks found");
            return;
        }
        employeeView.showTaskList(taskList, getEmployeeNameById(employeeId), this::getEmployeeNameById);
        Task updateTask = employeeView.updateTaskStatus();
        employeeService.validateTaskStatus(updateTask);
        boolean isUpdated = employeeService.updateTaskStatus(updateTask);
        if (isUpdated) {
            employeeView.displayMessage("Success: Task updated successfully");
        } else {
            employeeView.displayMessage("Failed: Task update failed");
        }
    }

    private void handleMyTasks(int employeeId) {
        List<Task> taskList = employeeService.getTaskList(employeeId);
        if (taskList.isEmpty()) {
            employeeView.displayMessage("No tasks found");
        } else {
            employeeView.showTaskList(taskList, getEmployeeNameById(employeeId), this::getEmployeeNameById);
        }
    }

    public String getEmployeeNameById(int employeeId) {
        return employeeService.getEmployeeName(employeeId);
    }


}
