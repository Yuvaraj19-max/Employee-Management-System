package service;

import java.util.List;

import Exceptions.InvalidSalaryException;
import dao.EmployeeDAO;
import dao.EmployeeDAOImpl;
import model.Employee;
import java.util.logging.Logger;

public class EmployeeServiceImpl implements EmployeeService{
	
	private final EmployeeDAO dao = new EmployeeDAOImpl();
	private static final Logger logger =
			Logger.getLogger(EmployeeServiceImpl.class.getName());

	@Override
	public boolean addEmployee(Employee employee) throws InvalidSalaryException {
		if(employee.getSalary() <=0) {
		    throw new InvalidSalaryException("Salary must be greater than zero");
		}
		
		if (!employee.getEmail().endsWith("@gmail.com")) {
	        logger.info("Only Gmail addresses are allowed.");
	        return false;
	    } 	

	    if(employee.getName() == null || employee.getName().trim().length() < 3) {
	    	logger.warning("Invalid Employe Name");
	        return false;
	    }
	    if(employee.getPhone().length() != 10) {

	    	logger.warning("Invalid Phone Number");

	        return false;
	    }
	    
		return dao.addEmployee(employee);
		}

	@Override
	public List<Employee> getAllEmployees() {
		
		return dao.getAllEmployees();
	}

	@Override
	public Employee getEmployeeById(int id) {
		return dao.getEmployeeById(id);
	}

	@Override
	public boolean updateSalary(int id, double salary) {
		return dao.updateSalary(id, salary);
	}

	@Override
	public boolean deleteEmployee(int id) {
		return dao.deleteEmployee(id);
	}
		
		

}
