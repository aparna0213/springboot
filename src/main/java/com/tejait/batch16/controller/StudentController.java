package com.tejait.batch16.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.tejait.batch16.model.Employee;
import com.tejait.batch16.model.Student;
import com.tejait.batch16.service.StudentService;

@RestController
@RequestMapping("Student")//class level path
public class StudentController {
	@Autowired
	StudentService Service;
	@RequestMapping(value="savestu",method=RequestMethod.POST)//method level path
	public ResponseEntity<Student> saveStudent(@RequestBody Student stu){
	Student savedstu=Service.saveStudent(stu);
	ResponseEntity<Student> response=new ResponseEntity<Student>(savedstu,HttpStatus.CREATED);
	return response;

}
	@RequestMapping(value="updateStu",method=RequestMethod.PUT)
	public ResponseEntity<Student> updateStudent(@RequestBody Student stu){
		Student updateStu=Service.updateStudent(stu);
		return new ResponseEntity<Student>(updateStu,HttpStatus.OK) ;
		
	}
	@RequestMapping(value="deleteStu/{id}",method=RequestMethod.DELETE)
	public ResponseEntity<Student> deleteStudent(@PathVariable Integer id){
	                      Service.deleteStudent(id);
		return new ResponseEntity<Student>(HttpStatus.OK) ;
		
	}
}
