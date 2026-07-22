package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Election;
import com.ELuD.vunavote.entity.Student;

import java.util.List;
import java.util.Optional;

public interface ElectionService {
    Election createElection(Election election);

    Optional<Election> findById(Long id);

    List<Election> findByDepartmentId(Long departmentId);

    List<Election> findByType(String type);

//    Optional<Election> updateElection(Long id, Election updatedElection);

    void deleteElection(Long id);

//    Election getAvailableElections(Student student);

    List<Election> getAllElections();

    List<Election> getAvailableElections(Student student);
}

