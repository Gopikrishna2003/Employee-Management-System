package com.ems;
import java.sql.*;
import java.util.*;

public class EmployeeDAOImpl implements EmployeeDAO {
	    @Override
	    public void addEmployee(Employee emp) {
	        String query = "INSERT INTO employees(name, salary, department) VALUES (?, ?, ?)";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(query)) {

	            ps.setString(1, emp.getName());
	            ps.setDouble(2, emp.getSalary());
	            ps.setString(3, emp.getDepartment());
	            ps.executeUpdate();

	            System.out.println("Employee added successfully!");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
         
	    @Override
	    public List<Employee> getAllEmployees() {
	        List<Employee> list = new ArrayList<>();
	        String query = "SELECT * FROM employees";

	        try (Connection con = DBConnection.getConnection();
	             Statement st = con.createStatement();
	             ResultSet rs = st.executeQuery(query)) {

	            while (rs.next()) {
	                list.add(new Employee(
	                        rs.getInt("id"),
	                        rs.getString("name"),
	                        rs.getDouble("salary"),
	                        rs.getString("department")
	                ));
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	    }
        @Override
	    public void updateEmployee(Employee emp) {
	        String query = "UPDATE employees SET name=?, salary=?, department=? WHERE id=?";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(query)) {

	            ps.setString(1, emp.getName());
	            ps.setDouble(2, emp.getSalary());
	            ps.setString(3, emp.getDepartment());
	            ps.setInt(4, emp.getId());

	            ps.executeUpdate();
	            System.out.println("Employee updated!");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
        @Override
	    public void deleteEmployee(int id) {
	        String query = "DELETE FROM employees WHERE id=?";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(query)) {

	            ps.setInt(1, id);
	            ps.executeUpdate();
	            System.out.println("Employee deleted!");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
        @Override
	    public List<Employee> searchEmployee(String keyword) {
	        List<Employee> list = new ArrayList<>();
	        String query = "SELECT * FROM employees WHERE name LIKE ? OR department LIKE ?";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(query)) {

	            ps.setString(1, "%" + keyword + "%");
	            ps.setString(2, "%" + keyword + "%");

	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                list.add(new Employee(
	                        rs.getInt("id"),
	                        rs.getString("name"),
	                        rs.getDouble("salary"),
	                        rs.getString("department")
	                ));
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	    }
}
