package com.ELuD.vunavote.repository;

import com.ELuD.vunavote.entity.Department;
import com.ELuD.vunavote.entity.Staff;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StaffRepo extends JpaRepository<Staff, Long> {
    Optional<Staff> findByEmail(String email);

    boolean existsByEmail(String email);

    public Optional<Department> findStaffByDepartment(Staff Id, Department id);
}
