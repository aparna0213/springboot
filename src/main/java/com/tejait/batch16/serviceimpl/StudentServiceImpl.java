package com.tejait.batch16.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tejait.batch16.model.Student;
import com.tejait.batch16.repository.StudentRepository;
import com.tejait.batch16.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService{
	@Autowired
	StudentRepository repository;

	@Override
	public Student saveStudent(Student stu) {
		String fullname=stu.getFname().concat(stu.getLname());
		stu.setFullname(fullname);
		Student savedStu=repository.save(stu);
		// TODO Auto-generated method stub
		return  savedStu;
	}

	@Override
	public Student updateStudent(Student stu) {
	    return repository.save(stu);
	}

	@Override
	public Student deleteStudent(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	
	

	
	

}
