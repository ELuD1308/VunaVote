package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Candidate;
import com.ELuD.vunavote.entity.Student;
import com.ELuD.vunavote.repository.CandidateRepo;
import com.ELuD.vunavote.repository.StudentRepo;

import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Objects;

@Service
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepo candidateRepo;
    private final StudentRepo studentRepo;

    public CandidateServiceImpl(CandidateRepo candidateRepo, StudentRepo studentRepo) {
        this.candidateRepo = candidateRepo;
        this.studentRepo = studentRepo;
    }

    @Override
    @PreAuthorize("hasRole('ADMIN') or hasRole('STAFF')")
    public Candidate addCandidate(Candidate candidate) {
        return candidateRepo.save(candidate);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN') or hasRole('STAFF')")
    public Optional<Candidate> findByStudentMatric(String matricNo) {
        return studentRepo.findByMatricNo(matricNo)
                .flatMap(candidateRepo::findByStudent);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN') or hasRole('STAFF')")
    public List<Candidate> findByElection(Long electionId) {
        return candidateRepo.findByElectionId(electionId);
    }

   @Override
   @PreAuthorize("hasRole('ADMIN') or hasRole('STAFF')")
   public Candidate updateCandidate(String matricNo, Candidate updatedCandidate) {
       Student student = studentRepo.findByMatricNo(matricNo)
               .orElseThrow(() -> new IllegalArgumentException("Student not found with matric: " + matricNo));

       Candidate candidate = candidateRepo.findByStudent(student)
               .orElseThrow(() -> new IllegalArgumentException("Candidate not found for matric: " + matricNo));

       candidate.setStudent(updatedCandidate.getStudent());
       candidate.setPosition(updatedCandidate.getPosition());
       candidate.setElection(updatedCandidate.getElection());

       return candidateRepo.save(candidate);
   }

    @PreAuthorize("hasRole('ADMIN') or hasRole('STAFF')")
    @Override
    public void deleteCandidate(String matricNo) {
        Student student = studentRepo.findByMatricNo(matricNo)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with matric: " + matricNo));

        Candidate candidate = candidateRepo.findByStudent(student)
                .orElseThrow(() -> new IllegalArgumentException("Candidate not found for matric: " + matricNo));

        candidateRepo.delete(Objects.requireNonNull(candidate));
    }

    // Only accounts with ROLE_ADMIN can execute this method
    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    @Override
    public void disqualifyCandidate(String matricNo) {
        Student student = studentRepo.findByMatricNo(matricNo)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with matric: " + matricNo));

        Candidate candidate = candidateRepo.findByStudent(student)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found for matric: " + matricNo));
        
        candidate.setDisqualified(true);
        candidateRepo.save(candidate);
    }
}

