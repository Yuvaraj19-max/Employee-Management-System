package main;

import java.util.List;
import java.util.Scanner;

import Exceptions.InvalidSalaryException;
import dao.EmployeeDAO;
import dao.EmployeeDAOImpl;
import model.Employee;
import service.EmployeeService;
import service.EmployeeServiceImpl;

public class EmployeeDriver {

    public static void main(String[] args) {

    	EmployeeService service = new EmployeeServiceImpl();
        
        boolean flag=true;
        while(flag) {
        Scanner sc = new Scanner(System.in);
        System.out.println("====================================");
        System.out.println(" Employee Management System");
        System.out.println("====================================");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Search Employee By ID");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. Exit");
        
        
        System.out.println("Enter your choice:");
        int choice=sc.nextInt();
        switch(choice){
        	
        case 1:
        	 System.out.print("Enter Name : ");
        	    String name = sc.next();

        	    System.out.print("Enter Email : ");
        	    String email = sc.next();

        	    System.out.print("Enter Department : ");
        	    String department = sc.next();

        	    System.out.print("Enter Salary : ");
        	    double salary = sc.nextDouble();

        	    System.out.print("Enter Phone : ");
        	    String phone = sc.next();
        	    
        	    Employee employee = new Employee( name, email,department, salary, phone  );
        	    try {

        	        service.addEmployee(employee);

        	        System.out.println("Employee Added Successfully");

        	    } catch (InvalidSalaryException e) {

        	        System.out.println(e.getMessage());

        	    }
        		break;
        		
        case 2:
        	List<Employee> employees = dao.getAllEmployees();
        	
        	for (Employee emp : employees) {
        		System.out.println(emp);
        		System.out.println("---------------------");
        	}
        		break;
        		
        case 3:
        	System.out.println("Enter Employee Id: ");
        	int id=sc.nextInt();
        	
        	Employee emp=dao.getEmployeeById(id);
        	
        	if(emp != null) {
        		System.out.println(emp);
        	}
        	System.out.println("Empolyee not found");
        		break;
        case 4:
        	System.out.println("Enter Employee Id:");
        	int Id=sc.nextInt();
        	System.out.println("Enter New Salary:");
        	double Salary=sc.nextDouble();
        	dao.updateSalary(Id, Salary);
        		break;
        case 5:
        	System.out.println("Enter your id:");
        	int id1=sc.nextInt();
        	dao.deleteEmployee(id1);
        		break;
        case 6:
        	flag=false;
        	System.out.println("Thankyou for visiting");
        		break;
        		default:
        			System.out.println("enter correct choice");
        		}
        }
        
    }

}