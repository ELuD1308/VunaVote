package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Department;
import com.ELuD.vunavote.entity.Staff;

import java.util.Optional;

public interface StaffService {
    Staff addStaff (Staff Id);

    Optional<Staff> findById(Staff id);

    Optional<Department> findStaffByDepartment (Staff Id, Department id);
}
