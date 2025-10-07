package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Election;
import com.ELuD.vunavote.repository.ElectionRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ElectionServiceImpl implements ElectionService{

    private final ElectionRepo electionRepo;

    public List<Election> getElectionsByDepartment(Long deptId) {
        return electionRepo.findByDepartmentId(deptId);
    }

//    public Election createElection(Election election, boolean isStaff) {
//        if (!isStaff && election.getType().equals("GENERAL")) {
//            throw new IllegalStateException("Only staff can create general elections");
//        }
//        return electionRepo.save(election);
//    }

    public void startElection(Long id, boolean isStaff) {
        if (!isStaff) {
            throw new IllegalStateException("Only staff can start elections");
        }
        // fetch, set status = ACTIVE, save
    }

    public void endElection(Long id, boolean isStaff) {
        if (!isStaff) {
            throw new IllegalStateException("Only staff can end elections");
        }
        // fetch, set status = ENDED, save
    }

    @Override
    public Election createElection(Election election) {
        return electionRepo.save(election);
    }

    @Override
    public Optional<Election> findById(Long id) {
        return electionRepo.findById(id);
    }

    @Override
    public List<Election> findByDepartmentId(Long departmentId) {
        return electionRepo.findByDepartmentId(departmentId);
    }

    @Override
    public List<Election> findByType(String type) {
        return electionRepo.findByType(type);
    }

    public List<Election> findByDepartmentOrGeneral(Long departmentId) {
        List<Election> general = electionRepo.findByType("GENERAL");
        List<Election> departmental = electionRepo.findByDepartmentId(departmentId);
        general.addAll(departmental);
        return general;
    }


//    @Override
//    public Optional<Election> updateElection(Long id, Election updatedElection) {
//        return electionRepo.findById(id)
//                .map(election -> {
//                        election.setTitle(updatedElection.getTitle());
//
//                    return electionRepo.save(election);
//                });
//    }

    @Override
    public void deleteElection(Long id) {
        Election election = electionRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No election with inputted id"));
        electionRepo.delete(election);
    }
}
