package com.HospitalManagement.HospitalManagement.repository;

import com.HospitalManagement.HospitalManagement.dto.BloodGroupCountResponseEntity;
import com.HospitalManagement.HospitalManagement.entity.Patient;
import com.HospitalManagement.HospitalManagement.entity.type.BloodGroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    Patient findByname(String name);

    @Query("SELECT p FROM Patient p WHERE p.bloodGroup = ?1")
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup);

    @Query("SELECT p FROM Patient p WHERE p.birthDate > :birthDate")
    List<Patient> findByBornAfterDate(@Param("birthDate") LocalDate birthDate);

    @Query("SELECT new com.HospitalManagement.HospitalManagement.dto.BloodGroupCountResponseEntity(p.bloodGroup , count(p) )FROM Patient p WHERE p.bloodGroup IS NOT NULL GROUP BY bloodGroup")
    List<BloodGroupCountResponseEntity> countEachBloodGroupType();

    @Transactional
    @Modifying
    @Query("UPDATE  Patient p SET p.name = :name WHERE p.id = :id")
    int updateNameWithId(@Param("name") String name, @Param("id") Long id);

    @Query(value = "select * FROM patient", nativeQuery = true)
    Page<Patient> findAllPatient(Pageable pageable);

//    @Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments a LEFT JOIN FETCH a.doctor")
@Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments")
    List<Patient> findAllPatientWithAppointment();
}
