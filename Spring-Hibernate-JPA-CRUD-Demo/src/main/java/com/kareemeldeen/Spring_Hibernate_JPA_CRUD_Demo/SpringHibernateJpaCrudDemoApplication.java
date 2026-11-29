package com.kareemeldeen.Spring_Hibernate_JPA_CRUD_Demo;

import com.kareemeldeen.Spring_Hibernate_JPA_CRUD_Demo.dao.EmployeeDAO;
import com.kareemeldeen.Spring_Hibernate_JPA_CRUD_Demo.entity.Employee;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class SpringHibernateJpaCrudDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringHibernateJpaCrudDemoApplication.class, args);
	}



	@Bean
	CommandLineRunner clrunner (EmployeeDAO employeeDAO) {
		return runner ->{

			//Arrays for employees data
			/*
			String [] firstNames = {"Salah","Mekky","Mohamed","Sameer","Ahmed"};
			String [] lastNames = {"Abdoul","Sariaqosy","Salah","Bahgat","Radwan"};
			String [] emails = {"salah@email" , "Mekky@email","Mohamed@email" , "Sameer@email" , "Ahmed@email"};
			*/


			//Adding new employees to employee table
			/*
			for(int i = 0 ; i < firstNames.length; i++){
				createEmployee(employeeDAO,firstNames[i],lastNames[i],emails[i]);
			}

			System.out.println("Employess have been added successfully!");
			*/





			//Retrieve an employee by its ID
//			findEmployeeById(employeeDAO,11);

			System.out.println("***----------------------------------***");

			//Retrieving all employess
//			findAllEmployees(employeeDAO);


			System.out.println("***----------------------------------***");


			//Retrieving all employees by last name
//			findEmployeesByLastName(employeeDAO,"Salah");

			System.out.println("***----------------------------------***");


			//Update an employee
//			Employee employee = employeeDAO.findById(2);
//			employee.setEmail("KareemEldeen@email");
//			employee.setFirstName("Kareemeldeen");
//			employee.setLastName("Ahmed");
//
//			updateEmployee(employeeDAO,employee);

			System.out.println("***----------------------------------***");



			//Delete an employee
//			deleteEmployee(employeeDAO,1);



			//Delete all employees
			deleteAllEmployees(employeeDAO);


		};
	}





	//Define Functions

	//Adding new employee to our table
	private void createEmployee(EmployeeDAO dao , String firstName , String lastName, String email){
		System.out.println("Creating employee ...");
		Employee employee = new Employee(firstName, lastName, email);
		dao.save(employee);
	}

	//Searching in a specific employee in our table using employee ID
	private void findEmployeeById(EmployeeDAO dao, int id){
		System.out.println("Retrieving employee with ID: "+id);
		Employee employee = dao.findById(id);
		System.out.println(employee.toString());
	}

	//Retrieving all employees in the table
	private void findAllEmployees(EmployeeDAO dao){
		List<Employee> employees = dao.findAll();
		for(Employee employee : employees){
			System.out.println(employee.toString());
		}
	}


	//Retrieving all employees with specific last name
	private void findEmployeesByLastName(EmployeeDAO dao, String lastName){
		System.out.println("Retrieving employees who have last name: "+lastName);
		List<Employee> employees = dao.findByLastName(lastName);
		for(Employee employee : employees){
			System.out.println(employee.toString());
		}
	}


	//Updating an employee
	private void updateEmployee(EmployeeDAO dao, Employee employee){
		System.out.println("Updating employee with given data ...");
		dao.update(employee);
	}


	//Deleting an employee
	private void deleteEmployee(EmployeeDAO dao, int id){
		System.out.println("Deleting employee with given data ...");
		try{
			dao.delete(id);
		} catch (Exception e) {
			System.out.println(e.getMessage());
        }
	}


	//Deleting all employess
	private void deleteAllEmployees(EmployeeDAO dao){
		System.out.println("Deleting all employees ...");
		int deletedRows = dao.deleteAll();
		System.out.println(deletedRows + " employess deleted successfully!");
	}







}
