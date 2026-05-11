package com.session12_btap1.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Tự động tạo Getter, Setter, toString, equals, hashCode
@NoArgsConstructor
@AllArgsConstructor
public class HospitalRecord {
    private Long id;
    private String patientName;
    private String diagnosis;
    private String department;
}
