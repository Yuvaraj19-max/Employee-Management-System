package service;

import java.util.List;

import Exceptions.InvalidSalaryException;
import model.Employee;

public interface EmployeeService {
	boolean addEmployee(Employee employee) throws InvalidSalaryException;

    List<Employee> getAllEmployees();

    Employee getEmployeeById(int id);

    boolean updateSalary(int id, double salary);

    boolean deleteEmployee(int id);
}
