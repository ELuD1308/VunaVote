package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Department;
import com.ELuD.vunavote.entity.Election;
import com.ELuD.vunavote.entity.ElectionStatus;
import com.ELuD.vunavote.entity.Staff;
import com.ELuD.vunavote.repository.ElectionRepo;
import com.ELuD.vunavote.repository.StaffRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StaffServiceImpl implements StaffService {

    private final StaffRepo staffRepo;
    private final ElectionRepo electionRepo;

    @Override
    public Optional<Staff> findById(Long id) {
        return staffRepo.findById(id);
    }

    @Override
    public Optional<Department> findStaffByDepartment(Staff Id, Department id) {
        return staffRepo.findStaffByDepartment(Id,id);
    }

    @Override
    public List<Staff> getAllStaff() {
        return staffRepo.findAll();
    }

    @Override
    public Election startElection(Long electionId) {
        Election election = electionRepo.findById(electionId)
                .orElseThrow(() -> new IllegalArgumentException("Election not found"));
        election.setStatus(ElectionStatus.STARTED);
        return electionRepo.save(election);
    }

    @Override
    public Election endElection(Long electionId) {
        Election election = electionRepo.findById(electionId)
                .orElseThrow(() -> new IllegalArgumentException("Election not found"));
        election.setStatus(ElectionStatus.ENDED);
        return electionRepo.save(election);
    }
}
