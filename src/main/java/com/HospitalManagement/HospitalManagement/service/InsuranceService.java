package com.HospitalManagement.HospitalManagement.service;

import com.HospitalManagement.HospitalManagement.entity.Insurance;
import com.HospitalManagement.HospitalManagement.entity.Patient;
import com.HospitalManagement.HospitalManagement.repository.InsuranceRepository;
import com.HospitalManagement.HospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance , Long patientId){
         Patient patient = patientRepository.findById(patientId)
                 .orElseThrow(() -> new EntityNotFoundException("Patient not Found with id :- " + patientId));

         patient.setInsurance(insurance);
         insurance.setPatient(patient);

         return patient;
    }

    @Transactional
    public Patient disassociatePatientFromInsurance(Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        patient.setInsurance(null);
        return patient;
    }
}
