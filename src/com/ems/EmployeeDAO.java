package com.ems;

import java.util.List;
public interface EmployeeDAO {
	    void addEmployee(Employee emp);
	    List<Employee> getAllEmployees();
	    void updateEmployee(Employee emp);
	    void deleteEmployee(int id);
	    List<Employee> searchEmployee(String keyword);
}
