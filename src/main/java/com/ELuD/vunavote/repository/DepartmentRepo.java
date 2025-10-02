package com.ELuD.vunavote.repository;

import com.ELuD.vunavote.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepo extends JpaRepository<Department, Long> {
    Optional<Department> findByCode(String code);   // e.g. "CSE", "MTH"

    Optional<Department> findByName(String name);

    boolean existsByCode(String code);
}
