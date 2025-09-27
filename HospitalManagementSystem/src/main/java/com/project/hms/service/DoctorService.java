package com.project.hms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.project.hms.model.Doctor;
import com.project.hms.repository.DoctorRepository;
@Service
public class DoctorService {
private DoctorRepository repository;

public DoctorService(DoctorRepository repository) {
	super();
	this.repository = repository;
}

public Doctor saveDoctor(Doctor doctor) {
	// TODO Auto-generated method stub
	return repository.save(doctor);
}

public List<Doctor> findAllDoctors() {
	// TODO Auto-generated method stub
	return repository.findAll();
}

public Doctor findDoctorById(int id) {
	// TODO Auto-generated method stub
	return repository.findById(id).orElse(new Doctor());
}



public void deleteDoctor(int id) {
	// TODO Auto-generated method stub
	repository.deleteById(id);
}

}
