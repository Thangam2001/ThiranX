package service;

import exception.AddTaskException;
import model.Employee;
import model.Task;
import repository.EmployeeRepository;

import java.util.List;

public class EmployeeService {
    private EmployeeRepository employeeRepository;

    public EmployeeService (EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Task> getTaskList(int employeeId) {
        return employeeRepository.getTaskList(employeeId);
    }

    public String getEmployeeName(int employeeId) {
        return employeeRepository.getEmployeeName(employeeId);
    }

    public void validateTaskStatus(Task updateTask) throws AddTaskException {
        if (updateTask == null) {
            throw new AddTaskException("Task cannot be null");
        }

        if (updateTask.getTaskID() ==0 ) {
            throw new AddTaskException("Task Id is required");
        }

        if(updateTask.getStatus()==null ){
            throw new AddTaskException("Status cannot be null");
        }
    }

    public boolean updateTaskStatus(Task updateTask) {
        if (updateTask == null) {
            return false;
        }
        return employeeRepository.updateTaskStatus(updateTask);
    }

    public List<Employee> getColleagues(int employeeId) {
        return employeeRepository.getColleagues(employeeId);
    }

    public boolean reassignTask(int taskId, int newOwnerId, int employeeId) {
        return employeeRepository.reassignTask(taskId,newOwnerId, employeeId);
    }

    public List<String> getNotifications(int employeeId) {
        return employeeRepository.getUnreadNotifications(employeeId);
    }

    public void clearNotifications(int employeeId) {
        employeeRepository.markNotificationsAsRead(employeeId);
    }
}
