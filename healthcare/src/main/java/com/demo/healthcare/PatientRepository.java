package com.demo.healthcare;

import org.springframework.data.repository.CrudRepository;

public interface PatientRepository extends CrudRepository<Patient , Long> {
}
