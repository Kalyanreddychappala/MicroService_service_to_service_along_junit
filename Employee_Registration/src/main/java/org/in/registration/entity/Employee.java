package org.in.registration.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="emp")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
	@Id
	private int eno;
	private String ename;
	private float esal;
	private String eaddr;

}
