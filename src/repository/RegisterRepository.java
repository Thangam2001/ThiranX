package repository;

import db.DBConnection;
import model.Employee;

import java.sql.*;

public class RegisterRepository {
    public boolean saveEmployee(Employee employee){
        String insert="Insert into employees (name,email,password,dob,mobileNo,role,reportingTo) values (?,?,?,?,?,?,?)";

        try(Connection con= DBConnection.getCon(); PreparedStatement statement=con.prepareStatement(insert, Statement.RETURN_GENERATED_KEYS)){

            statement.setString(1, employee.getName());
            statement.setString(2, employee.getEmail());
            statement.setString(3, employee.getPassword());
            statement.setString(4, employee.getDob());
            statement.setString(5, employee.getMobileNo());
            statement.setString(6, employee.getRole().name());
            statement.setInt(7, employee.getReportingTo());

            int affected=statement.executeUpdate();
            if(affected>0){
                try(ResultSet rs=statement.getGeneratedKeys()){
                    if(rs.next()){
                        employee.setEmployeeID(rs.getInt(1));
                    }
                }
                return true;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    public boolean existsByEmail (String email) {
        String checkEmailQuery="Select 1 from employees where email=?";
        try(Connection con= DBConnection.getCon(); PreparedStatement statement= con.prepareStatement(checkEmailQuery)){
            statement.setString(1,email);
            try(ResultSet rs =statement.executeQuery()){
                return rs.next();
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
