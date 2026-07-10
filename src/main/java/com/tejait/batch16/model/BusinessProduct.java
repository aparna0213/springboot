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

@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name="business_product")
public class BusinessProduct {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;//primaryId //not null
	private int appId;
	private String purposeOfLoan;
	private String natureOfBusiness;
	private int tenure;
	private long loanAmount;

}
