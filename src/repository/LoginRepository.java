package repository;

import db.DBConnection;
import model.Employee;
import model.Role;
import java.sql.*;

public class LoginRepository {

    public Employee authenticate (String email) {
        String query = "SELECT * FROM employees WHERE email = ? ";
        try (Connection con = DBConnection.getCon();
             PreparedStatement ps =
                     con.prepareStatement(query)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Employee emp = new Employee();
                emp.setEmployeeID(rs.getInt("employeeID"));
                emp.setName(rs.getString("name"));
                emp.setEmail(rs.getString("email"));
                emp.setPassword(rs.getString("password"));

                emp.setRole(Role.valueOf(rs.getString("role").toUpperCase()));
                return emp;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
