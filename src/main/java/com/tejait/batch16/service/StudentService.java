package com.tejait.batch16.service;

import com.tejait.batch16.model.Student;

public interface StudentService {

	Student saveStudent(Student stu);

	Student updateStudent(Student stu);

	//Student deleteStudent(Integer id);

	Student deleteStudent(int id);



}
