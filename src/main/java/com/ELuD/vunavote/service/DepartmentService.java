package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Department;

import java.util.List;
import java.util.Optional;

public interface DepartmentService {
    Department addDepartment(Department department);

    Optional<Department> findById(Long id);

    List<Department> findAllDepartments();

    Optional<Department> updateDepartment(Long id, Department updatedDepartment);

    void deleteDepartment(String name);

    List<Department> getAllDepartments();
}
