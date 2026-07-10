package com.tejait.batch16.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tejait.batch16.model.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	//jpa performs operations on entity not on a table
	//insert into employee value(?,?,?,?);--jpql or hql
	//hql-hiebernate query language
	//jpql--java          query language
	//insert into employee_16 values(?,?,?,?,?,?,?);
	
	public List<Employee> findByDept(String dept);
	public List<Employee> findByFnameAndLname(String fname, String lname);
	public List<Employee> findByFnameOrLname(String fname, String lname);
	public List<Employee> findBySalary(long salary);
	public List<Employee>findBySalaryBetween(long salary,long salary1);
	public List<Employee> findByAge(int age);
	public List<Employee> findByAgeBetween(int age,int age1);
	public List<Employee> findByAgeLessThan(int age);
	public List<Employee>findByAgeLessThanEqual(int age);
	public List<Employee>findByAgeGreaterThan(int age);
	public List<Employee> findByAgeGreaterThanEqual(int age);
	public List<Employee> findByFullnameAfter(String Fullname);
	public List<Employee>findByFullnameBefore(String Fullname);
	public List<Employee>findByAgeIsNull();
	public List<Employee>findByAgeIsNotNull();
	public List<Employee>findByFnameStartingWith(String Fname);
	public List<Employee>findByFnameEndingWith(String Fname);
	public List<Employee>findByFnameContaining(String Fname);
	public List<Employee>findByAgeOrderByLnameDesc(int age);
	public List<Employee>findByLnameNot(String Fname);
	public List<Employee>findByFnameLike(String Fname);
	public List<Employee>findByFnameNotLike(String Fname);
	public List<Employee>findByAgeTrue();
	public List<Employee>findByFnameIgnoreCase(String Fname);
//===========search filters=========================
	public List<Employee>findByEmpCodeStartingWith(String empCode);
	public List<Employee>findByEmpCodeEndingWith(String empCode);
	public List<Employee>findByEmpCodeContaining(String empCode);
	public List<Employee>findByEmpCodeNotContaining(String empCode);
	public List<Employee>findByEmpCode(String empCode);
	public List<Employee>findByEmpCodeNot(String empCode);
	
	//=============================================
	@Query("select e from Employee e")//jpa query
	public List<Employee>getAll();
	
	@Query(value="select * from Employee_16",nativeQuery=true)//sql query
	public List<Employee>getAllEmps();
	
	//@Query("select e from employee e where e.dept=?1")
//	public List<Employee>findByDepartment(String dept);
	
	@Query("select e from Employee e where e.dept=:department")
	public List<Employee>findByDeptData(@Param("department") String dept);
	
	@Query("select e from Employee e where e.fname=?1 and e.lname=?2")
	public List<Employee>findByFirstnameAndLastname(String fname,String lname);
	
	@Query("select distinct(e.dept) from Employee e")
	public List<Employee>getDistinctDept();
	
	@Query("select e from Employee e where concat(e.id,e.fname,e.lname,e.age,e.dept,e.salary,e.empCode) like %?1%")
	public List<Employee> searchTerm(String searchTerm );
	
	
	
	
	
	
	

}
