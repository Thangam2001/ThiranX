package view;

import model.Employee;
import model.Task;
import model.TaskStatus;
import java.util.Date;
import java.util.List;
import java.util.Scanner;


public class EmployeeView {
    private final Scanner scanner = new Scanner(System.in);

    public int getMenuChoice() {
        System.out.println("""
                \n ==== Welcome to Employee Dashboard =====
                1. My tasks
                2. Update task status
                3. Reassign a task
                4. View task details
                5. Notifications
                6. Logout""");
        System.out.print("Please select an option: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void showTaskList(List<Task> taskList, String employeeName, java.util.function.Function<Integer, String> nameResolver) {
        System.out.println("\n==================================================");
        String displayName = employeeName == null || employeeName.isBlank() ? "EMPLOYEE" : employeeName.toUpperCase();
        System.out.println("        " + displayName + "'S ASSIGNED TASKS");
        System.out.println("==================================================");

        if (taskList.isEmpty()) {
            System.out.println(" !!! NO TASKS FOUND !!!");
            System.out.println("==================================================");
            return;
        }

        boolean hasVisibleTasks = false;
        for (Task task : taskList) {
                hasVisibleTasks = true;
                String assignedByName = nameResolver.apply(task.getAssignedBy());
                System.out.println("\n[ TASK ID: " + task.getTaskID() + " ]");

                System.out.println("--------------------------------------------------");
                System.out.println("TITLE: " + task.getTaskName());
                System.out.println("PRIORITY: " + task.getPriority());
                System.out.println("STATUS: " + task.getStatus().getDisplayName());
                System.out.println("ASSIGNED BY    : " + assignedByName);
                System.out.println("CREATED AT     : " + new Date(task.getCreatedTime()));
                System.out.println("DUE DATE: " + new Date(task.getDueDate()));
                System.out.println("DESCRIPTION    : ");
                System.out.println("  -> " + task.getDescription());

                System.out.println("--------------------------------------------------");
        }

        if (!hasVisibleTasks) {
            System.out.println(" !!! NO ACTIVE TASKS FOUND !!!");
            System.out.println("==================================================");
        }
    }

    public Task updateTaskStatus() {
        Task task = new Task();

        task.setTaskID(promptForInt("Please enter the task ID: "));

        while (task.getStatus() == null) {
            System.out.println("Enter the task status: (in_progress, completed, cancelled)");
            String status = scanner.nextLine().trim();

            if (status.equalsIgnoreCase("in_progress")) {
                task.setStatus(TaskStatus.IN_PROGRESS);
            } else if (status.equalsIgnoreCase("completed")) {
                task.setStatus(TaskStatus.COMPLETED);
            } else if (status.equalsIgnoreCase("cancelled")) {
                task.setStatus(TaskStatus.CANCELLED);
            } else {
                displayMessage("Invalid status. Please enter in_progress, completed, or cancelled.");
            }
        }
        return task;
    }

    public int promptForInt(String s) {
        System.out.println(s);
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void showEmployeeList(List<Employee> colleagues) {
        System.out.println("\n==== My Colleagues List ====");
        for (Employee employee : colleagues) {
            System.out.println();
            System.out.println("EmployeeID: " + employee.getEmployeeID());
            System.out.println("Employee Name: " + employee.getName());
            System.out.println("Employee Email: " + employee.getEmail());
            System.out.println("Employee Mobile Number: " + employee.getMobileNo());
        }
    }

    public void showNotifications(List<String> notifications) {
        System.out.println("\n--- NEW NOTIFICATIONS ---");
        for (int i = 0; i < notifications.size(); i++) {
            System.out.println((i + 1) + ". " + notifications.get(i));
        }
        System.out.println("-------------------------"
        );
    }

    public void displayFullTaskDetails(Task task, String managerName) {
        System.out.println("\n========================================");
        System.out.println("       DETAILED TASK REPORT           ");

        System.out.println("========================================");
        System.out.println("TASK ID      : " +
                task.getTaskID());
        System.out.println("TITLE        : " + task.getTaskName());

        System.out.println("----------------------------------------");
        System.out.println("PRIORITY     : " + task.getPriority());
        System.out.println("STATUS       : " + task.getStatus().getDisplayName());
        System.out.println("ASSIGNED BY  : " + managerName);
        System.out.println("CREATED ON   : " + new java.util.Date(task.getCreatedTime()));
        System.out.println("DUE DATE     : " + new java.util.Date(task.getDueDate()));

        System.out.println("----------------------------------------");
        System.out.println("DESCRIPTION  : ");

        System.out.println(task.getDescription());

        System.out.println("========================================\n");
    }
}
