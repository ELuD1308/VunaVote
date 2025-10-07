package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Department;
import com.ELuD.vunavote.entity.Election;
import com.ELuD.vunavote.entity.Staff;

import java.util.List;
import java.util.Optional;

public interface StaffService {
    Optional<Staff> findById(Long id);

    Optional<Department> findStaffByDepartment (Staff Id, Department id);

    List<Staff> getAllStaff();

    Election startElection(Long electionId);

    Election endElection(Long electionId);
}
