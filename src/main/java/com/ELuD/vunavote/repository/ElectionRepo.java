package com.ELuD.vunavote.repository;

import com.ELuD.vunavote.entity.Election;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ElectionRepo extends JpaRepository<Election, Long> {
    List<Election> findByDepartmentId(Long departmentId);   // departmental elections
    List<Election> findByType(String type);                 // general vs departmental
    Optional<Election> findByElectionName(String electionName);
}
