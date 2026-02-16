package com.HospitalManagement.HospitalManagement;

import com.HospitalManagement.HospitalManagement.dto.BloodGroupCountResponseEntity;
import com.HospitalManagement.HospitalManagement.entity.Patient;
import com.HospitalManagement.HospitalManagement.entity.type.BloodGroupType;
import com.HospitalManagement.HospitalManagement.repository.PatientRepository;
import com.HospitalManagement.HospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository() {
        List<Patient> patientList = patientRepository.findAllPatientWithAppointment();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethods() {
//      Patient patient = patientService.getPatientById(1L);
//        Patient patient = patientRepository.findByname("Rahul Sharma");
//        System.out.println(patient);

        //List<Patient> patientList = patientRepository.findByBloodGroup(BloodGroupType.O_POSITIVE);

        // List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(1995 , 3 , 15));

        Page<Patient> patientList = patientRepository.findAllPatient(PageRequest.of(0 , 2 , Sort.by("name")));

        for (Patient patients : patientList) {
            System.out.println(patients);
        }

//        List<Object[]> bloodGroupList = patientRepository.countEachBloodGroupType();
//
//        for (Object[] objects : bloodGroupList) {
//            System.out.println(objects[0] + " " + objects[1]);
//        }

//        int rowsUpdated = patientRepository.updateNameWithId("Parth Sharma" , 1L);
//        System.out.println(rowsUpdated);

//        List<BloodGroupCountResponseEntity> bloodGroupList = patientRepository.countEachBloodGroupType();
//
//        for (BloodGroupCountResponseEntity bloodGroupCountResponseEntity : bloodGroupList) {
//            System.out.println(bloodGroupCountResponseEntity);
//        }

    }
}
