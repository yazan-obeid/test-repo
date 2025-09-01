package com.erpprojectv1.erpprojectv1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.erpprojectv1.erpprojectv1.model.EmployeeModel;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeModel, Long> {

     @Query("SELECT e FROM EmployeeModel e WHERE e.department.id = :departmentId")
    List<EmployeeModel> findByDepartmentId(@Param("departmentId") Long departmentId);

}
