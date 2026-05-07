package db;

import model.Employee;
import model.Role;
import repository.RegisterRepository;
import util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseInitializer {
    public static void initializeDefaultAdmin() {
        if (!hasManager()) {
            System.out.println("No manager found in the database. Creating default admin...");
            createDefaultAdmin();
        }
    }

    private static boolean hasManager() {
        String query = "SELECT COUNT(*) FROM employees WHERE role = 'MANAGER'";
        try (Connection con = DBConnection.getCon();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error checking for existing manager: " + e.getMessage());
        }
        return false;
    }

    private static void createDefaultAdmin() {
        RegisterRepository registerRepo = new RegisterRepository();
        Employee admin = new Employee();
        admin.setName("Admin");
        admin.setEmail("admin@thiranx.com");
        admin.setPassword(PasswordUtil.hashPassword("Admin@123"));
        admin.setDob("2000-01-01");
        admin.setMobileNo("9876543210");
        admin.setRole(Role.MANAGER);
        admin.setReportingTo(0);

        if (registerRepo.saveEmployee(admin)) {
            System.out.println("Default admin (Manager) created successfully!");
            System.out.println("Email: admin@thiranx.com");
            System.out.println("Password: Admin@123");
        } else {
            System.err.println("Failed to create default admin.");
        }
    }
}
