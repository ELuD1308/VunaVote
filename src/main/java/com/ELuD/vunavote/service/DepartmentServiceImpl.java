package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Department;
import com.ELuD.vunavote.repository.DepartmentRepo;
import lombok.RequiredArgsConstructor;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService{
    DepartmentRepo departmentRepo;

    public DepartmentServiceImpl(DepartmentRepo departmentRepo) {
        this.departmentRepo = departmentRepo;
    }

    @Override
    public Department addDepartment(Department department) {
        return departmentRepo.save(department);
    }

    @Override
    public Optional<Department> findById(Long id) {
        return departmentRepo.findById(id);
    }

    public Optional<Department> findDepartmentByCode(String code){
        return departmentRepo.findByCode(code);
    }

    public Optional<Department> findDepartmentByName(String name){
        return departmentRepo.findByName(name);
    }

    @Override
    public List<Department> findAllDepartments() {
        return departmentRepo.findAll();
    }

    @Override
    public Optional<Department> updateDepartment(Long id, Department updatedDepartment) {
        return departmentRepo.findById(id)
                .map(department -> {
                        department.setName(updatedDepartment.getName());
                        department.setCode(updatedDepartment.getCode());
                        return departmentRepo.save(updatedDepartment);
                });

    }

    @Override
    public void deleteDepartment(String name) {
        Department department = departmentRepo.findByName(name)
                .orElseThrow(() -> new IllegalArgumentException("Department not found"));
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentRepo.findAll();
    }
}
