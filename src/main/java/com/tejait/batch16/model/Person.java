package com.tejait.batch16.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name="person_b16")
public class Person {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int pid;
	private String name;
	private int age;
	
	@OneToOne(mappedBy = "perPan",cascade = CascadeType.ALL)
	private Pan pan;
	
	@OneToMany(mappedBy = "ordPer",cascade = CascadeType.ALL)
	private List<Orders>orders;
	
	@JsonIgnore
	@ManyToMany
	@JoinTable(name="person_items",
			joinColumns = @JoinColumn(name="pid"),
	inverseJoinColumns =@JoinColumn(name="iid")
			)
	private List<Items>items;
	
	

}
