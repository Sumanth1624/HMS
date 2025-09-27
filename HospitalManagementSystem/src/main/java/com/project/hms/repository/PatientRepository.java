package com.project.hms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import com.project.hms.model.Patient;
@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer>{

}
