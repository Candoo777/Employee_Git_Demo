package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="cts_emp_info")
@Data //@Getter @Setter @ToString @RequiredArgsConstructor @EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor 
public class Employee {
	
	@Id
	@Column(name="empno")
	@Min(value = 1,message = "Emp Id cannot be -ve")
	private int empId;
	@NotBlank(message = "Emp Name cannot be empty/blank/null")
	@Column(name="ename",nullable = false,length = 10)
	@Size(min = 6,max = 50,message = "Name length should be between 6 to 50")
	private String empName;
	@Min(value = 10000,message = "salary cannot be below 1000")
	@Max(value = 100000,message = "salary cannot be above 100000")
	private int empSal;
	@NotEmpty(message = "Designation cannot be empty/null")
	private String empDesg;
	
	
	
	
	
}
