package com.teks.Hiberbate.insertingDataBase;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class studentDetails {
	
	@Id
	private int S_No;
	private String S_Name;
	private double Salary;
	
	public studentDetails() {
		System.out.println("Default constructor Called...");
	}
	public studentDetails(int S_No , String S_Name , double Salary) {
		System.out.println("This is Parametrised Constructor.. ");
		this.S_No=S_No;
		this.S_Name=S_Name;
		this.Salary=Salary;
	}
	public studentDetails(int S_No) {
		this.S_No=S_No;
	}
	
	public int getS_No() {
		return this.S_No;
	}
	public void setS_No(int s_No) {
		this.S_No = s_No;
	}
	public String getS_Name() {
		return this.S_Name;
	}
	public void setS_Name(String s_Name) {
		this.S_Name = s_Name;
	}
	public double getSalary() {
		return this.Salary;
	}
	public void setSalary(double salary) {
		this.Salary = salary;
	}
	
	public void getDetails() {
		System.out.println(S_No+" "+S_Name+" "+Salary);
	}
	
	

}
