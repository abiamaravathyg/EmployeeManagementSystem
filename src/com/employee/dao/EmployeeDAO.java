
package com.employee.dao;
import java.util.ArrayList;
import java.util.List;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.employee.model.Employee;

public class EmployeeDAO {

    String url = "jdbc:mysql://localhost:3306/employee_db";
    String username = "root";
    String password = System.getenv("DB_PASSWORD");

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    // 1. Add Employee
    public void addEmployee(Employee emp) {
        String sql = "INSERT INTO employees (name, age, department, salary, email) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setInt(2, emp.getAge());
            ps.setString(3, emp.getDepartment());
            ps.setDouble(4, emp.getSalary());
            ps.setString(5, emp.getEmail());

            ps.executeUpdate();
            System.out.println("Employee Added Successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. View Employees
    public void viewEmployees() {
        String sql = "SELECT * FROM employees";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println("----------------------");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Email: " + rs.getString("email"));
            }

            if (!found) {
                System.out.println("No Employees Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. Search Employee
    public void searchEmployee(int id) {
        String sql = "SELECT * FROM employees WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Employee Found!");
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Age: " + rs.getInt("age"));
                    System.out.println("Department: " + rs.getString("department"));
                    System.out.println("Salary: " + rs.getDouble("salary"));
                    System.out.println("Email: " + rs.getString("email"));
                } else {
                    System.out.println("Employee Not Found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. Update Employee
    public void updateEmployee(Employee emp) {
        String sql = "UPDATE employees SET name=?, age=?, department=?, salary=?, email=? WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setInt(2, emp.getAge());
            ps.setString(3, emp.getDepartment());
            ps.setDouble(4, emp.getSalary());
            ps.setString(5, emp.getEmail());
            ps.setInt(6, emp.getId());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Employee Updated Successfully!");
            } else {
                System.out.println("Employee ID Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 5. Delete Employee
    public void deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Employee Deleted Successfully!");
            } else {
                System.out.println("Employee ID Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public List<Employee> getAllEmployees() {

        List<Employee> employees = new ArrayList<>();

        String sql = "SELECT * FROM employees";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Employee emp = new Employee();

                emp.setId(rs.getInt("id"));
                emp.setName(rs.getString("name"));
                emp.setAge(rs.getInt("age"));
                emp.setDepartment(rs.getString("department"));
                emp.setSalary(rs.getDouble("salary"));
                emp.setEmail(rs.getString("email"));

                employees.add(emp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return employees;
    }
}

