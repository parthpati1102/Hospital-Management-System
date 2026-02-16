package com.HospitalManagement.HospitalManagement.dto;

import com.HospitalManagement.HospitalManagement.entity.type.BloodGroupType;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BloodGroupCountResponseEntity{
    private BloodGroupType bloodGroupType;
    private Long count;
}
