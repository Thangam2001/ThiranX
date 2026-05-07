package view;

import model.Priority;
import model.Task;
import model.TaskStatus;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class TaskView {
    private Scanner sc = new Scanner(System.in);

    public Task addTaskMenu() {
        System.out.println("\n ==== Add Task Form ==== ");
        Task task = new Task();

        System.out.println("Enter Task Name: ");
        task.setTaskName(sc.nextLine());

        System.out.println("Enter Task Description: ");
        task.setDescription(sc.nextLine());

        System.out.println("Enter Task Assigned To: (Enter EmployeeID) ");
        task.setAssignedTo(sc.nextInt());
        sc.nextLine();

        System.out.println("Enter Task Priority (p1,p2,p3): ");
        String priority = sc.nextLine();

        if (priority.equalsIgnoreCase("p1")) {
            task.setPriority(Priority.P1);
        } else if (priority.equalsIgnoreCase("p2")) {
            task.setPriority(Priority.P2);
        } else if (priority.equalsIgnoreCase("p3")) {
            task.setPriority(Priority.P3);
        }

        System.out.println("Enter Task Due Date (dd-MM-yyyy): ");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {
            try {
                String dueDateInput = sc.nextLine();
                LocalDate date =
                        LocalDate.parse(dueDateInput, formatter);
                long dueDate =
                        date.atStartOfDay(ZoneId.systemDefault())
                                .toInstant()
                                .toEpochMilli();

                task.setDueDate(dueDate);
                break;
            } catch (Exception e) {
                System.out.println("Invalid format! Please enter date as dd-MM-yyyy:");
            }
        }

        task.setStatus(TaskStatus.PENDING);
        return task;
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void viewTaskStatus(Map<String, List<Task>> taskStatus) {
        if (taskStatus.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        for (Map.Entry<String, List<Task>> entry
                : taskStatus.entrySet()) {
            System.out.println("\nEmployee: " +
                    entry.getKey());

            System.out.println("------------------------- --");

            for (Task task : entry.getValue()) {
                System.out.println("\nTask ID: " + task.getTaskID() + "\nTask Name: " + task.getTaskName() + "\nTask Status: " + task.getStatus().getDisplayName() + "\nTask Due Date: " + new java.util.Date(task.getDueDate()) + "\nTask Priority: " + task.getPriority());
            }
        }
    }

    public void displaySummaryReport(Map<TaskStatus, Integer> summary, int managerID) {
        System.out.println("\n==== Summary Report for Manager ID: " + managerID + " ====");
        int totalTasks = 0;
        for (int count : summary.values()) {
            totalTasks += count;
        }

        if (totalTasks == 0) {
            System.out.println("No tasks found to generate report.");
            return;
        }

        System.out.println("Total Tasks Assigned: " + totalTasks);
        System.out.println("----------------------------------------");
        for (Map.Entry<TaskStatus, Integer> entry : summary.entrySet()) {
            double percentage = (totalTasks > 0) ? (entry.getValue() * 100.0 / totalTasks) : 0;
            System.out.printf("- %-12s: %d (%.1f%%)\n", entry.getKey().getDisplayName(), entry.getValue(), percentage);
        }
        System.out.println("----------------------------------------");
    }

    public Task updatePriorityMenu() {
        System.out.println("\n ==== Add Task Form ==== ");
        Task task = new Task();

        System.out.println("Enter Task ID: ");
        task.setTaskID(sc.nextInt());
        sc.nextLine();

        System.out.println("Enter Task Priority (p1,p2,p3): ");
        String priority = sc.nextLine();

        if (priority.equalsIgnoreCase("p1")) {
            task.setPriority(Priority.P1);
        } else if (priority.equalsIgnoreCase("p2")) {
            task.setPriority(Priority.P2);
        } else if (priority.equalsIgnoreCase("p3")) {
            task.setPriority(Priority.P3);
        }

        return task;
    }
}
