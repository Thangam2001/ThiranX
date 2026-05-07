package repository;

import db.DBConnection;
import model.Employee;
import model.Priority;
import model.Task;
import model.TaskStatus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {
    public List<Task> getTaskList(int employeeId) {
        List<Task> taskList = new ArrayList<>();
        String getQuery = "Select * from task where assignedTo=?";
        try (Connection connection = DBConnection.getCon(); PreparedStatement statement = connection.prepareStatement(getQuery)) {
            statement.setInt(1, employeeId);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Task task = new Task();
                task.setTaskID(resultSet.getInt("taskId"));
                task.setTaskName(resultSet.getString("taskName"));
                task.setDescription(resultSet.getString("description"));
                task.setAssignedBy(resultSet.getInt("assignedBy"));
                task.setAssignedTo(resultSet.getInt("assignedTo"));
                task.setPriority(Priority.valueOf(resultSet.getString("priority")));
                task.setCreatedTime(resultSet.getTimestamp("createdTime").getTime());
                task.setDueDate(resultSet.getLong("dueDate"));
                task.setStatus(TaskStatus.valueOf(resultSet.getString("status")));
                taskList.add(task);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return taskList;
    }

    public String getEmployeeName(int employeeId) {
        String employeeName = "";
        String getNameQuery = "Select name from employees where employeeId=?";
        try (Connection connection = DBConnection.getCon(); PreparedStatement statement = connection.prepareStatement(getNameQuery)) {
            statement.setInt(1, employeeId);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                employeeName = resultSet.getString("name");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return employeeName;
    }

    public boolean updateTaskStatus(Task updateTask) {
        String updateQuery = "Update task set status=? where taskID=?";
        try (Connection con = DBConnection.getCon(); PreparedStatement statement = con.prepareStatement(updateQuery)) {
            statement.setString(1, updateTask.getStatus().name());
            statement.setInt(2, updateTask.getTaskID());

            int updateCount = statement.executeUpdate();
            if (updateCount > 0) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Employee> getColleagues(int employeeId) {
        List<Employee> teammates = new ArrayList<>();

        String query = "SELECT * FROM employees WHERE reportingTo = (SELECT reportingTo FROM employees WHERE employeeID = ?) AND employeeID != ?";

        try (Connection con = DBConnection.getCon(); PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, employeeId);
            ps.setInt(2, employeeId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Employee emp = new Employee();

                emp.setEmployeeID(rs.getInt("employeeID"));

                emp.setName(rs.getString("name"));

                emp.setEmail(rs.getString("email"));
                teammates.add(emp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return teammates;
    }

    public boolean reassignTask(int taskId, int newOwnerId, int employeeId) {
        String updateQuery = "Update task set assignedTo=?, status=? where taskID=?";
        String notifyQuery = "INSERT INTO notifications (employeeID, message) VALUES (?,?)";
        try (Connection con = DBConnection.getCon(); PreparedStatement statement = con.prepareStatement(updateQuery)) {
            statement.setInt(1, newOwnerId);
            statement.setInt(3, taskId);
            statement.setString(2, TaskStatus.PENDING.name());
            int updateCount = statement.executeUpdate();
            if (updateCount > 0) {
                try (PreparedStatement statement1=con.prepareStatement(notifyQuery)){
                    statement1.setInt(1, newOwnerId);
                    statement1.setString(2, "New Task ReAssigned: " +getTaskName(taskId)+" from "+getEmployeeName(employeeId));
                    int added=statement1.executeUpdate();
                    if(added > 0){
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private String getTaskName(int taskId) {
        String taskName = "";
        String getNameQuery = "Select taskName from task where taskID=?";
        try(Connection con=DBConnection.getCon(); PreparedStatement statement=con.prepareStatement(getNameQuery)){
            statement.setInt(1, taskId);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                taskName = resultSet.getString("taskName");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return taskName;
    }

    public List<String> getUnreadNotifications(int employeeId) {
        List<String> unreadNotifications = new ArrayList<>();
        String query = "SELECT message FROM notifications WHERE employeeID = ? AND isRead = false";
        try (Connection con = DBConnection.getCon(); PreparedStatement statement = con.prepareStatement(query)) {
            statement.setInt(1, employeeId);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                unreadNotifications.add(resultSet.getString("message"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return unreadNotifications;
    }

    public void markNotificationsAsRead(int employeeId) {
        String query = "UPDATE notifications SET isRead = true WHERE employeeID = ?";
        try (Connection connection = DBConnection.getCon(); PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, employeeId);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
