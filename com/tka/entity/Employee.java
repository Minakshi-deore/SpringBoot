package com.tka.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {
	@Id
	int empId;
	String empName;
	String empCity;
	String empEmail;
	long empMobileNo;
	double empSalary;
	String joinDate;
	String empDept;
	int empAge;
	
	public Employee() {
		
	}

	public Employee(int empId, String empName, String empCity, String empEmail, long empMobileNo, double empSalary,
			String joinDate, String empDept, int empAge) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empCity = empCity;
		this.empEmail = empEmail;
		this.empMobileNo = empMobileNo;
		this.empSalary = empSalary;
		this.joinDate = joinDate;
		this.empDept = empDept;
		this.empAge = empAge;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmpCity() {
		return empCity;
	}

	public void setEmpCity(String empCity) {
		this.empCity = empCity;
	}

	public String getEmpEmail() {
		return empEmail;
	}

	public void setEmpEmail(String empEmail) {
		this.empEmail = empEmail;
	}

	public long getEmpMobileNo() {
		return empMobileNo;
	}

	public void setEmpMobileNo(long empMobileNo) {
		this.empMobileNo = empMobileNo;
	}

	public double getEmpSalary() {
		return empSalary;
	}

	public void setEmpSalary(double empSalary) {
		this.empSalary = empSalary;
	}

	public String getJoinDate() {
		return joinDate;
	}

	public void setJoinDate(String joinDate) {
		this.joinDate = joinDate;
	}

	public String getEmpDept() {
		return empDept;
	}

	public void setEmpDept(String empDept) {
		this.empDept = empDept;
	}

	public int getEmpAge() {
		return empAge;
	}

	public void setEmpAge(int empAge) {
		this.empAge = empAge;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empCity=" + empCity + ", empEmail=" + empEmail
				+ ", empMobileNo=" + empMobileNo + ", empSalary=" + empSalary + ", joinDate=" + joinDate + ", empDept="
				+ empDept + ", empAge=" + empAge + "]";
	}
	
	
}