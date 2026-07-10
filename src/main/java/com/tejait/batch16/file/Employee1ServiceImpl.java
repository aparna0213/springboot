package com.tejait.batch16.file;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class Employee1ServiceImpl  implements Employee1Service{
	Employee1Repository repository;

	@Override
	public Employee1Model saveEmp(Employee1Model emp) throws IOException {
		Employee1Model emps=repository.save(emp);
		File file=new File("D:\\Employee\\employee.xlsx");
		FileWriter fw=new FileWriter(file);
		fw.write(emps.getEid()+" "+emps.getDept()+" "+emps.getAge()+" "+emps.getEmpCode()+" "+emps.getName()+" "+emps.getSalary());
		fw.close();
		
	
		return emps;
	}

}