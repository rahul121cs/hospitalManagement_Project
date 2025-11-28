package com.Codecpt.hospitalManagement.repository;

import com.Codecpt.hospitalManagement.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // this is stereo type annotation

public interface PatientRepository extends JpaRepository<Patient,Long> {
}
