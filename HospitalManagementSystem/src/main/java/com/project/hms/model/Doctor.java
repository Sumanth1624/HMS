package com.project.hms.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

//import org.springframework.web.bind.annotation.CrossOrigin;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity
//@CrossOrigin("*")
public class Doctor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private String name;
private String gender;
private int age;
private String specialization;
private double salary;
private int exp;

@OneToMany(mappedBy="doctor")
@JsonIgnore
List<Patient> patients;
public Doctor() {
	// TODO Auto-generated constructor stub
}
public Doctor(int id, String name, String gender, int age, String specialization, double salary, int exp,
		List<Patient> patients) {
	super();
	this.id = id;
	this.name = name;
	this.gender = gender;
	this.age = age;
	this.specialization = specialization;
	this.salary = salary;
	this.exp = exp;
	this.patients = patients;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public int getAge() {
	return age;
}
public void setAge(int age) {
	this.age = age;
}
public String getSpecialization() {
	return specialization;
}
public void setSpecialization(String specialization) {
	this.specialization = specialization;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}
public int getExp() {
	return exp;
}
public void setExp(int exp) {
	this.exp = exp;
}
public List<Patient> getPatients() {
	return patients;
}
public void setPatients(List<Patient> patients) {
	this.patients = patients;
}
}
