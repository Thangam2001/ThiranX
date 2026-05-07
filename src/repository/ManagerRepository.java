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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ManagerRepository {
    public List<Employee> getEmployeeDetails (int managerID) {
        List<Employee> employeeList=new ArrayList<>();

        String getQuery="Select * from employees where reportingTo=?";
        try(Connection connection= DBConnection.getCon(); PreparedStatement statement= connection.prepareStatement(getQuery)){
            statement.setInt(1,managerID);

            ResultSet rs=statement.executeQuery();
            while(rs.next()){
                Employee employee=new Employee();
                employee.setEmployeeID(rs.getInt("employeeID"));
                employee.setName(rs.getString("name"));
                employee.setEmail(rs.getString("email"));
                employee.setDob(rs.getString("dob"));
                employee.setMobileNo(rs.getString("mobileNo"));
                employeeList.add(employee);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return employeeList;
    }

    public boolean removeEmployee (Employee employee) {
        boolean isRemove=false;

        String deleteQuery="Delete from employees where name=? and email=?";

        try(Connection con=DBConnection.getCon();PreparedStatement statement=con.prepareStatement(deleteQuery)){
            statement.setString(1,employee.getName());
            statement.setString(2,employee.getEmail());

            int result=statement.executeUpdate();
            if(result==1){
                isRemove=true;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return isRemove;
    }

    public boolean isValidEmployee (int employeeID) {
        String findQuery="Select 1 from employees where employeeID=?";
        try(Connection con =DBConnection.getCon();PreparedStatement statement=con.prepareStatement(findQuery)){
            statement.setInt(1, employeeID);

            ResultSet rs = statement.executeQuery();
            if(rs.next())
                return true;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public boolean addTask (Task newTask) {
        String addTaskQuery="Insert into task (taskName, description, assignedBy, assignedTo, priority, dueDate, status) values(?,?,?,?,?,?,?)";
        String notifyQuery = "INSERT INTO notifications (employeeID, message) VALUES (?,?)";
        try(Connection con =DBConnection.getCon();PreparedStatement statement=con.prepareStatement(addTaskQuery)){
            statement.setString(1, newTask.getTaskName());
            statement.setString(2, newTask.getDescription());
            statement.setInt(3, newTask.getAssignedBy());
            statement.setInt(4, newTask.getAssignedTo());
            statement.setString(5, newTask.getPriority().name());
            statement.setLong(6, newTask.getDueDate());
            statement.setString(7, newTask.getStatus().name());

            int affected = statement.executeUpdate();
            if(affected > 0){
                try (PreparedStatement statement1=con.prepareStatement(notifyQuery)){
                    statement1.setInt(1, newTask.getAssignedTo());
                    statement1.setString(2, "New Task Assigned: " +newTask.getTaskName());
                    int added=statement1.executeUpdate();
                    if(added > 0){
                        return true;
                    }
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public Map<String, List<Task>> viewTaskStatus (int managerID) {
        Map<String,List<Task>> list= new HashMap<>();
        String query="Select t.*, e.name As employee_name from task t inner join employees e on t.assignedTo=e.employeeID where t.assignedBY=?";
        try(Connection con=DBConnection.getCon();PreparedStatement statement= con.prepareStatement(query)){
            statement.setInt(1, managerID);

            ResultSet rs= statement.executeQuery();
            while(rs.next()){
                Task task=new Task();
                task.setTaskID(rs.getInt("taskID"));
                task.setTaskName(rs.getString("taskName"));
                task.setStatus(TaskStatus.valueOf(rs.getString("status")));
                task.setDueDate(rs.getLong("dueDate"));
                task.setPriority(Priority.valueOf(rs.getString("priority")));

                String employeeName=rs.getString("employee_name");
                list.computeIfAbsent(employeeName, k-> new ArrayList<>()).add(task);
            }
        }catch (SQLException e){
            e.printStackTrace();;
        }
        return list;
    }

    public Map<TaskStatus, Integer> getSummaryReport (int managerID) {
        Map<TaskStatus, Integer> summary = new HashMap<>();
        for (TaskStatus status : TaskStatus.values()) {
            summary.put(status, 0);
        }

        String query = "SELECT status, COUNT(*) as count FROM task WHERE assignedBy = ? GROUP BY status";
        try (Connection con = DBConnection.getCon(); PreparedStatement statement = con.prepareStatement(query)) {
            statement.setInt(1, managerID);

            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                TaskStatus status = TaskStatus.valueOf(rs.getString("status"));
                int count = rs.getInt("count");
                summary.put(status, count);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return summary;
    }

    public boolean updatepriority (Task updatePriority) {
        String query="Update task set priority=? where taskID=?";

        try(Connection con =DBConnection.getCon();PreparedStatement statement= con.prepareStatement(query)){
            statement.setString(1, updatePriority.getPriority().name());
            statement.setInt(2, updatePriority.getTaskID());

            int success=statement.executeUpdate();
            if(success>0){
                return true;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
