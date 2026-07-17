package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import model.Employee;
import service.EmployeeServiceImpl;
import util.DBConnection;

public class EmployeeDAOImpl implements EmployeeDAO{

	private static final String INSERT_EMPLOYEE =
            "INSERT INTO employee(name,email,department,salary,phone) VALUES(?,?,?,?,?)";
	private static final String GET_ALL_EMPLOYEES =
			"SELECT * FROM employee";
	private static final String GET_EMPLOYEE_BY_ID =
			"SELECT * FROM employee WHERE id = ?";
	private static final String UPDATE_SALARY =
			"UPDATE employee SET salary = ? WHERE id = ?";
	private static final String DELETE_EMPLOYEE =
	        "DELETE FROM employee WHERE id = ?";
	private static final Logger logger =
			Logger.getLogger(EmployeeServiceImpl.class.getName());

	@Override
	public boolean addEmployee(Employee employee) {
		try {
		    Connection con = DBConnection.getConnection();
		    PreparedStatement ps = con.prepareStatement(INSERT_EMPLOYEE);
		    ps.setString(1, employee.getName());
		    ps.setString(2, employee.getEmail());
		    ps.setString(3, employee.getDepartment());
		    ps.setDouble(4, employee.getSalary());
		    ps.setString(5, employee.getPhone());
		    
		    int rows = ps.executeUpdate();
		    
		    if(rows > 0) {
		    logger.info("Employee Added Successfully...");
		    }else {
		    	logger.warning("Employee not Added");
		    }
		    
		    
		    ps.close();
		    con.close();
		    
		} catch (Exception e) {
		    e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<Employee> getAllEmployees() {
		List<Employee> employeeList = new ArrayList<Employee>();
		ResultSet rs=null;
		
		try {
			Connection con = DBConnection.getConnection();
		    PreparedStatement ps = con.prepareStatement(GET_ALL_EMPLOYEES);
			    rs = ps.executeQuery(); 
		while (rs.next()) {

		    Employee employee = new Employee();

		    employee.setId(rs.getInt("id"));
		    employee.setName(rs.getString("name"));
		    employee.setEmail(rs.getString("email"));
		    employee.setDepartment(rs.getString("department"));
		    employee.setSalary(rs.getDouble("salary"));
		    employee.setPhone(rs.getString("phone"));

		    employeeList.add(employee);
		}
		rs.close();
        ps.close();
        con.close();
		}catch (Exception e) {
			    			e.printStackTrace();
			    			}
				return employeeList;
		
				}

	@Override
	public Employee getEmployeeById(int id) {
	Employee employee = null;
	
	ResultSet rs= null;
	
	    try {
		   Connection con = DBConnection.getConnection();
		   PreparedStatement ps = con.prepareStatement(GET_EMPLOYEE_BY_ID);
			ps.setInt(1, id);
			rs =ps.executeQuery();
			
			if(rs.next()) {
				employee = new Employee();
				    employee.setId(rs.getInt("id"));
				    employee.setName(rs.getString("name"));
				    employee.setEmail(rs.getString("email"));
				    employee.setDepartment(rs.getString("department"));
				    employee.setSalary(rs.getDouble("salary"));
				    employee.setPhone(rs.getString("phone"));
			}
			rs.close();
				
		} catch (SQLException e) {
			e.printStackTrace();
		}
	
		return employee;
	}

	@Override
	public boolean updateSalary(int id, double salary) {
		try {

			Connection con = DBConnection.getConnection();
		    PreparedStatement ps = con.prepareStatement(UPDATE_SALARY);
		    ps.setDouble(1, salary);
		    ps.setInt(2, id);
		    int rows = ps.executeUpdate();
		    if(rows > 0) {
		    	 logger.info("salary successfully added");
		    }
		    else {
		    	logger.warning("salary is not added");
		    }
		    con.close();
		    ps.close();
		}
		catch(Exception e) {
		    e.printStackTrace();
		}
		return false;	
	}

	@Override
	public boolean deleteEmployee(int id) {
		try {

			Connection con = DBConnection.getConnection();
		    PreparedStatement ps = con.prepareStatement(DELETE_EMPLOYEE);
		    ps.setInt(1, id);
		    int rows = ps.executeUpdate();
		    if(rows > 0) {
		    	 logger.info("Employee Deleted Successfully...");
	        } else {
	        	logger.warning("Employee Not Found...");
	        }
		    con.close();
		    ps.close();
		}
		catch(Exception e) {
		    e.printStackTrace();
		}
		return false;	
		
	}
	
}		

