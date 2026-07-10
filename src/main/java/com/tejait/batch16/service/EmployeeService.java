package com.tejait.batch16.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.tejait.batch16.model.Employee;

public interface EmployeeService  {
	public  Employee saveEmployee (Employee emp);

	public void deleteEmployee(Integer id);

	public Employee getEmployeeId(Integer id);

	public List<Employee> getAllEmployees();

	public Page<Employee> getAllPagination(int pageNum, int pageSize);

	public List<Employee> findByDept(String dept);

	public List<Employee> findByFnameAndLname(String fname, String lname);

	public List<Employee> findByLastnameOrFirstname(String fname, String lname);

	public List<Employee> findBySalary(long salary);

	public List<Employee> findBySalaryBetween(long salary,long salary1);

	public List<Employee> findByAge(int age);

	public List<Employee> findByAgeBetween(int age,int age1);

	public List<Employee> findByAgeLessThan(int age);

	public List<Employee> findByAgeLessThanEqual(int age);

	public List<Employee> findByAgeGreaterThan(int age);

	public List<Employee> findByAgeGreaterThanEqual(int age);

	public List<Employee> findByFullnameAfter(String Fullname);

	public List<Employee> findByFullnameBefore(String Fullname);
	
	public List<Employee> findByAgeIsNull();

	public List<Employee> findByAgeIsNotNull();

	public List<Employee> findByFnameStartingWith(String Fname);

	public List<Employee> findByFnameEndingWith(String Fname);

	public List<Employee> findByFnameContaining(String Fname);

	public List<Employee> findByAgeOrderByLnameDesc(int age);

	public List<Employee> findByLnameNot(String Lname);

	public List<Employee> findByFnameLike(String Fname);

	public List<Employee> findByFnameNotLike(String Fname);

	List<Employee> findByAgeTrue();

	public List<Employee> findByFnameIgnoreCase(String Fname);

	public List<Employee> dataSorting(String property,String orderTYpe);
	
	public List<Employee> searchFilters(String empCode, String type);

	public List<Employee> searchEmployees(String searchTerm);

	public Boolean existsById(Integer id);




	

	


	

	
		
	

}
