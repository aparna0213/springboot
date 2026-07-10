package com.tejait.batch16.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.tejait.batch16.model.Employee;
import com.tejait.batch16.repository.EmployeeRepository;
import com.tejait.batch16.service.EmployeeService;
@Service
public class EmployeeServiceImpl  implements EmployeeService{
	@Autowired
	EmployeeRepository repository;

	@Override
	public Employee saveEmployee(Employee emp) {
		String fullname=emp.getFname().concat(emp.getLname());
		emp.setFullname(fullname);
		Employee savedEmp=repository.save(emp);
		return savedEmp;
	}
	@Override
	public void deleteEmployee(Integer id) {
		repository.deleteById(5);
	}
	@Override
	public Employee getEmployeeId(Integer id) {
		return repository.findById(id).orElseThrow(()-> new RuntimeException("invalid id"+id));
	}
	@Override
	public List<Employee> getAllEmployees() {
		return repository.findAll();
		//return repository.getAll();
		//return repository.getAllEmps();
	}
	@Override
	public Page<Employee> getAllPagination(int pageNum, int pageSize) {
	       Pageable pageable=PageRequest.of(pageNum, pageSize);
	       return repository.findAll(pageable) ;
	}
	@Override
	public List<Employee> findByDept(String dept) {
		return repository.findByDept(dept);
	}
	@Override
	public List<Employee> findByFnameAndLname(String fname, String lname) {
		return repository.findByFnameAndLname(fname, lname);
	}

	@Override
	public List<Employee> findByLastnameOrFirstname(String fname, String lname) {
		return repository.findByFnameOrLname(fname, lname);
	}
	@Override
	public List<Employee> findBySalary(long salary) {
		return repository.findBySalary(salary);
	}
	@Override
	public List<Employee> findBySalaryBetween(long salary, long salary1) {
		return repository.findBySalaryBetween(salary, salary1);
	}
	@Override
	public List<Employee> findByAge(int age) {
		return repository.findByAge(age);
	}
	@Override
	public List<Employee> findByAgeBetween(int age,int age1) {
		return repository.findByAgeBetween(age, age1);
	}
	@Override
	public List<Employee> findByAgeLessThan(int age) {
		return repository.findByAgeLessThan(age);
	}
	@Override
	public List<Employee> findByAgeLessThanEqual(int age) {
		return repository.findByAgeLessThanEqual(age);
	}
	@Override
	public List<Employee> findByAgeGreaterThan(int age) {
		return repository.findByAgeGreaterThan(age);
	}
	@Override
	public List<Employee> findByAgeGreaterThanEqual(int age) {
		return repository.findByAgeGreaterThanEqual(age);
	}
	@Override
	public List<Employee> findByFullnameAfter(String Fullname) {
		return repository.findByFullnameAfter(Fullname);
	}
	@Override
	public List<Employee> findByFullnameBefore(String Fullname) {
		return repository.findByFullnameBefore(Fullname);
	}
	@Override
	public List<Employee> findByAgeIsNull() {
		
		return repository.findByAgeIsNull();
	}
	@Override
	public List<Employee> findByAgeIsNotNull() {
		return repository.findByAgeIsNotNull();
	}
	@Override
	public List<Employee> findByFnameStartingWith(String Fname) {
		return repository.findByFnameStartingWith(Fname);
	}
	@Override
	public List<Employee> findByFnameEndingWith(String Fname) {
		return repository.findByFnameEndingWith(Fname);
	}
	@Override
	public List<Employee> findByFnameContaining(String Fname) {
		return repository.findByFnameContaining(Fname);
	}
	@Override
	public List<Employee> findByAgeOrderByLnameDesc(int age) {
		return repository.findByAgeOrderByLnameDesc(age);
	}
	@Override
	public List<Employee> findByLnameNot(String Lname) {
		return repository.findByLnameNot(Lname);
	}
	@Override
	public List<Employee> findByFnameLike(String Fname) {
		
		return repository.findByFnameLike(Fname);
	}
	@Override
	public List<Employee> findByFnameNotLike(String Fname) {

		return repository.findByFnameNotLike(Fname);
	}
	@Override
	public List<Employee> findByAgeTrue() {
		return repository.findByAgeTrue();
	}
	@Override
	public List<Employee> findByFnameIgnoreCase(String Fname) {
		return repository.findByFnameIgnoreCase(Fname);
	}
	@Override
	public List<Employee> dataSorting(String property,String orderType) {
		if(orderType.equalsIgnoreCase("DESE")) {
			return repository.findAll(Sort.by(Direction.DESC, property));
			
		}
		return repository.findAll(Sort.by(Direction.ASC, property));
		
		
	}
	@Override
	public List<Employee> searchFilters(String empCode, String type) {
		//business logic
		List<Employee>list= new ArrayList<>();//crating new variable to assigning value
		switch (type) {
		case com.tejait.batch16.constants.SearchFilters.START_WITH:
			list=repository.findByEmpCodeStartingWith(empCode);
			break;
		case com.tejait.batch16.constants.SearchFilters.END_WITH:
			list=repository.findByEmpCodeEndingWith(empCode);
			break;
		case  com.tejait.batch16.constants.SearchFilters.COMNTAINS:
			list=repository.findByEmpCodeContaining(empCode);
			break;
		case com.tejait.batch16.constants.SearchFilters.NOT_CONTAINS:
			list=repository.findByEmpCodeNotContaining(empCode);
			break;
		case com.tejait.batch16.constants.SearchFilters.EQUALS:
			list=repository.findByEmpCode(empCode);
			break;
		case com.tejait.batch16.constants.SearchFilters.NOT_EQUALS:
			list=repository.findByEmpCodeNot(empCode);
		
		default:
			throw new IllegalArgumentException("Unexpected value: " );
		}
		return list;
	}
	@Override
	public List<Employee> searchEmployees(String searchTerm) {
		
		return repository.searchTerm(searchTerm);
	}
	
	@Override
	public Boolean existsById(Integer id) {

		return repository.existsById(id);
	}
	

}
