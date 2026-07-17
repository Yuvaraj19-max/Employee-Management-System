package dao;

import java.util.List;

import model.Employee;

public interface EmployeeDAO {
	
	boolean addEmployee(Employee employee);
	
	List<Employee> getAllEmployees();
	
	Employee getEmployeeById(int id);
	
	boolean updateSalary(int id, double salary);

	boolean deleteEmployee(int id);
}