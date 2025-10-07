package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Candidate;
import com.ELuD.vunavote.entity.Student;
import com.ELuD.vunavote.repository.CandidateRepo;
import com.ELuD.vunavote.repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepo candidateRepo;
    private final StudentRepo studentRepo;

    @Override
    public Candidate addCandidate(Candidate candidate) {
        return candidateRepo.save(candidate);
    }

    @Override
    public Optional<Candidate> findByStudentMatric(String matricNo) {
        return studentRepo.findByMatricNo(matricNo)
                .flatMap(candidateRepo::findByStudent);
    }

    @Override
    public List<Candidate> findByElection(Long electionId) {
        return candidateRepo.findByElectionId(electionId);
    }

    @Override
    public Optional<Candidate> getCandidateByName(String firstName, String lastName) {
        return candidateRepo.findByName(firstName, lastName);
    }

//    @Override
//    public Candidate updateCandidate(String matricNo, Candidate updatedCandidate) {
//        Student student = studentRepo.findByMatricNo(matricNo)
//                .orElseThrow(() -> new IllegalArgumentException("Student not found with matric: " + matricNo));
//
//        Candidate candidate = candidateRepo.findByStudent(student)
//                .orElseThrow(() -> new IllegalArgumentException("Candidate not found for matric: " + matricNo));
//
//        candidate.setFullName(updatedCandidate.getFullName());
//        candidate.setPosition(updatedCandidate.getPosition());
//        candidate.setElection(updatedCandidate.getElection());
//
//        return candidateRepo.save(candidate);
//    }

    @Override
    public void deleteCandidate(String matricNo) {
        Student student = studentRepo.findByMatricNo(matricNo)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with matric: " + matricNo));

        Candidate candidate = candidateRepo.findByStudent(student)
                .orElseThrow(() -> new IllegalArgumentException("Candidate not found for matric: " + matricNo));

        candidateRepo.delete(candidate);
    }
}

