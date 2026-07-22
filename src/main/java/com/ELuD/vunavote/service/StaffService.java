package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Candidate;
import com.ELuD.vunavote.entity.Election;
import com.ELuD.vunavote.entity.Staff;

import java.util.List;
import java.util.Optional;

public interface StaffService {

    Staff findByStaffId(String staffId);

    Election createElection(String staffId, Election election, Long departmentId);

    Election startElection(Long electionId, String staffId);

    Election endElection(Long electionId, String staffId);

    List<Election> getElectionsCreatedBy(String staffId);

    Candidate assignCandidate(Long electionId, Long positionId, Candidate candidate);

    Optional<Staff> getStaffById(String staffId);
}
