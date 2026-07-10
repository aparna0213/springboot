package com.tejait.batch16.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name="Student_b16")
public class Student {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)//auto increment
	
	 private int id;
	 private String fname;
	 private String lname;
	 private String fullname;
	 private String dept;
	 private int age;
	 private long marks;
	 private String gender;
	
	 

}
