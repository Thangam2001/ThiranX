package service;

import exception.AddTaskException;
import exception.RegistrationException;
import model.Employee;
import model.Task;
import repository.ManagerRepository;

import java.util.List;
import java.util.Map;


public class ManagerService {
    private ManagerRepository managerRepository;

    public ManagerService(ManagerRepository managerRepository){
        this.managerRepository=managerRepository;
    }
    public List<Employee> getEmployeesList (int managerID) {
        List<Employee> employeeList=managerRepository.getEmployeeDetails(managerID);
        return employeeList;
    }

    public boolean removeEmployee (Employee employee) throws RegistrationException {
        if(employee.getName()==null || employee.getName().trim().isEmpty()){
            throw new RegistrationException("Name is Required");
        }
        if(employee.getEmail()==null || !employee.getEmail().contains("@")){
            throw new RegistrationException("Invalid email format!");
        }

        return managerRepository.removeEmployee(employee);
    }

    public void validateTask(Task task) throws AddTaskException {

        if (task == null) {
            throw new AddTaskException("Task cannot be null");
        }

        if (task.getTaskName() == null || task.getTaskName().trim().isEmpty()) {
            throw new AddTaskException("Task name is required");
        }

        if (task.getDescription() == null || task.getDescription().trim().isEmpty()) {
            throw new AddTaskException("Task description is required");
        }

        if (task.getAssignedTo() <= 0) {
            throw new AddTaskException("Invalid employee ID");
        }

        if (!isValidEmployee(task.getAssignedTo())) {
            throw new AddTaskException("Employee not found");
        }

        if (task.getPriority() == null) {
            throw new AddTaskException("Task priority is required");
        }

        long currentTime = System.currentTimeMillis() / 1000;

        if (task.getDueDate() <= 0) {
            throw new AddTaskException("Due date is required");
        }

        if (task.getDueDate() < currentTime) {
            throw new AddTaskException("Due date cannot be in the past");
        }
    }

    private boolean isValidEmployee (int employeeID) {
        return managerRepository.isValidEmployee(employeeID);
    }

    public boolean addTask (Task newTask) {
        return managerRepository.addTask(newTask);
    }

    public Map<String, List<Task>> viewTaskStatus (int managerID) {
        return managerRepository.viewTaskStatus(managerID);
    }

    public Map<model.TaskStatus, Integer> getSummaryReport (int managerID) {
        return managerRepository.getSummaryReport(managerID);
    }

    public boolean updatepriority (Task updatePriority) {
        return managerRepository.updatepriority(updatePriority);
    }
}
