package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.*;
import com.ELuD.vunavote.enums.ElectionStatus;
import com.ELuD.vunavote.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StaffServiceImpl implements StaffService{

    private final StaffRepo staffRepo;
    private final ElectionRepo electionRepo;
    private final PositionRepo positionRepo;
    private final DepartmentRepo departmentRepo;
    private final CandidateRepo candidateRepo;

    public StaffServiceImpl(StaffRepo staffRepo, ElectionRepo electionRepo, PositionRepo positionRepo, DepartmentRepo departmentRepo, CandidateRepo candidateRepo) {
        this.staffRepo = staffRepo;
        this.electionRepo = electionRepo;
        this.positionRepo = positionRepo;
        this.departmentRepo = departmentRepo;
        this.candidateRepo = candidateRepo;
    }

    @Override
    public Staff findByStaffId(String staffNo) {
        return staffRepo.findByStaffNo(staffNo)
                .orElseThrow(() -> new IllegalArgumentException("Staff not found"));
    }

    @Override
    public Election createElection(String staffId, Election election, Long departmentId) {
        Staff staff = findByStaffId(staffId);

        // If department election, fetch department entity
        if (departmentId != null) {
            Department dept = departmentRepo.findById(departmentId)
                    .orElseThrow(() -> new IllegalArgumentException("Department not found"));
            election.setDepartment(dept);
        } else {
            election.setDepartment(null); // General election
        }

        election.setCreatedBy(staff);
        election.setStatus(ElectionStatus.PENDING);
        election.setCreatedAt(LocalDateTime.now());

        return electionRepo.save(election);
    }

    // ✅ Start an election
    @Override
    @Transactional
    public Election startElection(Long electionId, String staffId) {
        Staff staff = findByStaffId(staffId);

        Election election = electionRepo.findById(electionId)
                .orElseThrow(() -> new IllegalArgumentException("Election not found"));

        if (election.getStatus() == ElectionStatus.STARTED) {
            throw new IllegalStateException("Election is already ongoing");
        }

        election.setStatus(ElectionStatus.STARTED);
        election.setStartedBy(staff);
        election.setOpensAt(LocalDateTime.now());

        return electionRepo.save(election);
    }

    // ✅ End an election
    @Override
    @Transactional
    public Election endElection(Long electionId, String staffId) {
        Staff staff = findByStaffId(staffId);

        Election election = electionRepo.findById(electionId)
                .orElseThrow(() -> new IllegalArgumentException("Election not found"));

        if (election.getStatus() != ElectionStatus.STARTED) {
            throw new IllegalStateException("Election is not currently ongoing");
        }

        election.setStatus(ElectionStatus.ENDED);
        election.setEndedBy(staff);
        election.setClosesAt(LocalDateTime.now());

        return electionRepo.save(election);
    }

    // ✅ View all elections created by a specific staff
    @Override
    public List<Election> getElectionsCreatedBy(String staffId) {
        Staff staff = findByStaffId(staffId);
        return electionRepo.findByCreatedBy(staff);
    }

    // ✅ Assign candidate to a position in an election
    @Override
    @Transactional
    public Candidate assignCandidate(Long electionId, Long positionId, Candidate candidate) {
        Election election = electionRepo.findById(electionId)
                .orElseThrow(() -> new IllegalArgumentException("Election not found"));

        Position position = positionRepo.findById(positionId)
                .orElseThrow(() -> new IllegalArgumentException("Position not found"));

        candidate.setElection(election);
        candidate.setPosition(position);

        return candidateRepo.save(candidate);
    }

    @Override
    public Optional<Staff> getStaffById(String staffId) {
        return staffRepo.findByStaffNo(staffId);
    }
}
