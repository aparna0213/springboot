package com.tejait.batch16.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name="pan_b16")
public class Pan {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int pnid;
	private String pnNumber;
	//private LocalDate createdAt;
	@JsonIgnore
	@OneToOne
	@JoinColumn(name="pn_fkid")
	private Person perPan;
	

}
