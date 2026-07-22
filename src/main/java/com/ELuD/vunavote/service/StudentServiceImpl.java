package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.*;
import com.ELuD.vunavote.repository.*;
import com.ELuD.vunavote.enums.ElectionStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepo studentRepo;
    private final ElectionRepo electionRepo;
    private final CandidateRepo candidateRepo;
    private final VoteRepo voteRepo;

    public StudentServiceImpl(StudentRepo studentRepo, ElectionRepo electionRepo, CandidateRepo candidateRepo, VoteRepo voteRepo) {
        this.studentRepo = studentRepo;
        this.electionRepo = electionRepo;
        this.candidateRepo = candidateRepo;
        this.voteRepo = voteRepo;
    }

    @Override
    public Optional<Student> findByMatricNo(String matricNo) {
        return studentRepo.findByMatricNo(matricNo);
    }

    @Override
    public Student registerStudent(Student student) {
        return studentRepo.save(student);
    }

    @Override
    public List<Election> getAvailableElections(String matricNo) {
        Student student = studentRepo.findByMatricNo(matricNo)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

        // Fetch elections: departmental or general (open to all)
        return electionRepo.findAll().stream()
                .filter(election ->
                        election.getStatus() == ElectionStatus.STARTED &&
                                (election.getDepartment() == null ||
                                        election.getDepartment().equals(student.getDepartment()))
                )
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public Vote castVote(String matricNo, Long candidateId, Long electionId, Long positionId, Long ballotId) {
        Student student = studentRepo.findByMatricNo(matricNo)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

        Candidate candidate = candidateRepo.findById(candidateId)
                .orElseThrow(() -> new IllegalArgumentException("Candidate not found"));

        Election election = candidate.getElection();

        // Check if election is active
        if (election.getStatus() != ElectionStatus.STARTED) {
            throw new IllegalStateException("Election is not active");
        }

        // Check if student belongs to this department if it’s departmental
        if (election.getDepartment() != null &&
                !election.getDepartment().equals(student.getDepartment())) {
            throw new IllegalStateException("You cannot vote in another department’s election");
        }

        // Prevent duplicate voting
        boolean alreadyVoted = voteRepo.existsByStudentAndElection(student, election);
        if (alreadyVoted) {
            throw new IllegalStateException("You have already voted in this election");
        }

        // Create and save new vote
        Vote vote = new Vote();
        vote.setStudent(student);
        vote.setCandidate(candidate);
        vote.setElection(election);
        vote.setPosition(candidate.getPosition());
        return voteRepo.save(vote);
    }

    @Override
    public List<Vote> getVotesByStudent(String matricNo) {
        Student student = studentRepo.findByMatricNo(matricNo)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

        return voteRepo.findAllByStudent(student);
    }

    @Override
    public Student findByEmail(String email) {
        return studentRepo.findByEmail(email);
    }

    @Override
    public List<Student> getAllStudents() {
        return  studentRepo.findAll();
    }


}
