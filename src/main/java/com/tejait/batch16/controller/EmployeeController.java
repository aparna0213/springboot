package com.tejait.batch16.controller;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tejait.batch16.exceptions.DataNotFoundException;
import com.tejait.batch16.exceptions.DetailsAlreadyExists;
import com.tejait.batch16.exceptions.ExceededAttemptsException;
import com.tejait.batch16.exceptions.IdNotFoundException;
import com.tejait.batch16.model.Employee;
import com.tejait.batch16.service.EmployeeService;
@CrossOrigin
@RestController
@RequestMapping("employee")//==class level path
public class EmployeeController {
	@Autowired
	EmployeeService service;
	@PostMapping("saveEmp")
	//@RequestMapping(value="saveEmp" ,method=RequestMethod.POST)//method level path
	public ResponseEntity<Employee> saveEmployee( @RequestBody Employee emp){
		Employee savedEmp=service.saveEmployee(emp);
		ResponseEntity<Employee> response=new ResponseEntity<>(savedEmp, HttpStatus.CREATED);
		
		return response;
		
	}
	@PostMapping("updateEmp")
	//@RequestMapping(value="updateEmp",method=RequestMethod.PUT)
	public ResponseEntity<Employee> updateEmployee(@RequestBody Employee emp){
		Employee updateEmp=service.saveEmployee(emp);
		return new ResponseEntity<>(updateEmp,HttpStatus.OK) ;
		
	}
	@PostMapping("deleteEmp/{id}")
	//@RequestMapping(value="deleteEmp/{id}",method=RequestMethod.DELETE)
	public ResponseEntity<String> deleteEmployee(@PathVariable Integer id){
		service.deleteEmployee(id);
		return new ResponseEntity<>("deleted Employee id::"+id,HttpStatus.OK);
		
	}
	@PostMapping("getEmp/{id}")
	//@RequestMapping(value="getEmp/{id}",method=RequestMethod.GET)
	public ResponseEntity<Employee >getByEmployeeId(@PathVariable Integer id){
	Employee empObj=service.getEmployeeId(id);
	return new ResponseEntity<Employee>(empObj,HttpStatus.OK);
	
	}
	@GetMapping("getAll")
	//@RequestMapping(value="getAll",method=RequestMethod.GET)
	public ResponseEntity<List<Employee>>getAllEmps(){
		List<Employee> list=service.getAllEmployees();
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
		
	}
	@GetMapping("pagination")
	public Page<Employee> pagination(@RequestParam int pageNum,@RequestParam int pageSize){
		Page<Employee> page=service.getAllPagination(pageNum,pageSize);
		return page;
		
	}
	@GetMapping("findByDept")
	public ResponseEntity<List<Employee>>findbydept(String dept){
		List<Employee> list=service.findByDept(dept);
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
		
	}
	@GetMapping("findByfnameAndlname")
	public ResponseEntity<List<Employee>>findByfnameAndlname(String fname,String lname){
		List<Employee> list=service.findByFnameAndLname(fname, lname);
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
		
	}
	@GetMapping("findByLastnameOrFirstname")
	public ResponseEntity<List<Employee>>findByLastnameOrFirstname(String fname,String lname){
		List<Employee>list=service.findByLastnameOrFirstname(lname, lname);
		return  new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
		
	}
	@GetMapping("findbysalary")
	public ResponseEntity<List<Employee>>findBySalary(){
		List<Employee>list=service.findBySalary(20000);
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
		
	}
	@GetMapping("findBySalaryBetween")
	public ResponseEntity<List<Employee>>findBySalaryBetween(){
		List<Employee>list=service.findBySalaryBetween(20000, 200000);
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByAge")
	public ResponseEntity<List<Employee>>findByAge(){
		List<Employee>list=service.findByAge(28);
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
		
	}
	@GetMapping("findByAgeBetween")
	public ResponseEntity<List<Employee>>findByAgeBetween(){
		List<Employee> list=service.findByAgeBetween(20, 30);
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByAgeLessThan")
	public ResponseEntity<List<Employee>>findByAgeLessThan(){
		List<Employee>list=service.findByAgeLessThan(30);
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByAgeLessThanEqual")
	public ResponseEntity<List<Employee>>findByAgeLessThanEqual(){
		List<Employee>list=service.findByAgeLessThanEqual(28);
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByAgeGreaterThan")
	public ResponseEntity<List<Employee>>findByAgeGreaterThan(){
		List<Employee>list=service.findByAgeGreaterThan(22);
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByAgeGreaterThanEqual")
	public ResponseEntity<List<Employee>>findByAgeGreaterThanEqual(){
		List<Employee>list=service.findByAgeGreaterThanEqual(28);
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByFullnameAfter")
	public ResponseEntity<List<Employee>>findByFullnameAfter(){
		List<Employee>list=service.findByFullnameAfter("aparnapasupuleti");
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByFullnameBefore")
	public ResponseEntity<List<Employee>>findByFullnameBefore(){
		List<Employee>list=service.findByFullnameBefore("durgainganti");
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByAgeIsNull")
	public ResponseEntity<List<Employee>>findByAgeIsNull(){
		List<Employee>list=service.findByAgeIsNull();
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByAgeIsNotNull")
	public ResponseEntity<List<Employee>>findByAgeIsNotNull(){
		List<Employee>list=service.findByAgeIsNotNull();
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByFnameStartingWith")
	public ResponseEntity<List<Employee>>findByFnameStartingWith(){
		List<Employee>list=service.findByFnameStartingWith("a");
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByFnameEndingWith")
	public ResponseEntity<List<Employee>>findByFnameEndingWith(){
		List<Employee>list=service.findByFnameEndingWith("i");
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByFnameContaining")
	public ResponseEntity<List<Employee>>findByFnameContaining(){
		List<Employee>list=service.findByFnameContaining("p");
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByAgeOrderByLnameDesc")
	public ResponseEntity<List<Employee>>findByAgeOrderByLnameDesc(){
		List<Employee>list=service.findByAgeOrderByLnameDesc(25);
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByLnameNot")
	public ResponseEntity<List<Employee>>findByLnameNot(){
		List<Employee>list=service.findByLnameNot("i");
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByFnameLike")
	public ResponseEntity<List<Employee>>findByFnameLike(){
		List<Employee>list=service.findByFnameLike("%a%");
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("findByFnameNotLike")
	public ResponseEntity<List<Employee>>findByFnameNotLike(){
		List<Employee> list=service.findByFnameNotLike("%a%");
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
		
	}
	@GetMapping("findByAgeTrue")
	public ResponseEntity<List<Employee>>findByAgeTrue(){
		List<Employee> list=service.findByAgeTrue();
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
		
	}
	@GetMapping("findByFnameIgnoreCase")
	public ResponseEntity<List<Employee>>findByFnameIgnoreCase(){
	List<Employee> list=service.findByFnameIgnoreCase("a");
	return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("dataSorting")
	public ResponseEntity<List<Employee>>dataSorting(@RequestParam String property,@RequestParam String orderType){
		List<Employee>sortlist=service.dataSorting(property, orderType);
		return new ResponseEntity<List<Employee>>(sortlist,HttpStatus.OK);
	}
	
	@GetMapping("SearchFilters")
	public ResponseEntity<List<Employee>>searchFilters(@RequestParam String empCode, @RequestParam  String type){
		List<Employee>list=service.searchFilters(empCode,type);
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
		
	}
	
	@GetMapping("search/{searchTerm}")
	public ResponseEntity<List<Employee>>searchEmployees( @PathVariable String searchTerm){
		List<Employee>list=service.searchEmployees(searchTerm);
		return new ResponseEntity<List<Employee>>(list,HttpStatus.OK);
	}
	@GetMapping("existsById/{id}")
	public ResponseEntity<Boolean> existsById(@PathVariable Integer id){
		Boolean result=service.existsById(id);
		if(!result) {
			//throw new IdNotFoundException();
			//throw new DetailsAlreadyExists();
			//throw new DataNotFoundException();
			throw new ExceededAttemptsException();
			
		}
		return new ResponseEntity<>(result,HttpStatus.OK);
		
	}
	
	
	
	

	

	

}
