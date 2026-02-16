package com.HospitalManagement.HospitalManagement;

import com.HospitalManagement.HospitalManagement.entity.Appointment;
import com.HospitalManagement.HospitalManagement.entity.Insurance;
import com.HospitalManagement.HospitalManagement.entity.Patient;
import com.HospitalManagement.HospitalManagement.service.AppointmentService;
import com.HospitalManagement.HospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testInsurance(){
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030 , 12 , 30))
                .build();

        Patient patient = insuranceService.assignInsuranceToPatient(insurance , 1l);
        System.out.println(patient);

        Patient newPatient = insuranceService.disassociatePatientFromInsurance(patient.getId());

        System.out.println(newPatient);
    }

    @Test
    public void testAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2026 , 2 , 16, 14 , 0 , 0))
                .reason("I am suffering with the Typhoid")
                .build();

        var newAppointment = appointmentService.createNewAppointment(appointment , 2L , 1L);

        System.out.println(newAppointment);

        var updatedAppointment = appointmentService.reAssignAppointmentToAnotherDoctor(appointment.getId() ,  3L);

        System.out.println(updatedAppointment);
    }
}
