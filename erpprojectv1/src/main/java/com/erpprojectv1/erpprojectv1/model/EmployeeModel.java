package com.erpprojectv1.erpprojectv1.model;


import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "employees")
public class EmployeeModel {
    @GeneratedValue
    @Id
    private Long id;
    @Column(name = "name", nullable = false) @NonNull
    private String name;
    @Column(name = "phone_no", nullable = false) @NonNull
    private String phoneNo;
    @Column(name = "birth_date", nullable = false) @NonNull
    private Date birthDate;
    @Column(name = "address") 
    private String address;
    // is required to do that ?
    //private Long departmentId;

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private DepartmentModel department;
}
