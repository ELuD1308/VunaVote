package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Candidate;
import com.ELuD.vunavote.entity.Election;
import com.ELuD.vunavote.entity.Student;
import com.ELuD.vunavote.entity.Vote;
import com.ELuD.vunavote.repository.CandidateRepo;
import com.ELuD.vunavote.repository.ElectionRepo;
import com.ELuD.vunavote.repository.StudentRepo;
import com.ELuD.vunavote.repository.VoteRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VoteServiceImpl implements VoteService{
    VoteRepo voteRepo;
    StudentRepo studentRepo;
    ElectionRepo electionRepo;
    CandidateRepo candidateRepo;

//    @Override
//    public Vote castVote(Vote vote) {
//        return voteRepo.save(vote);
//    }

//    @Override
//    public Optional<Vote> findByStudentMatric(String matricNo) {
//        return studentRepo.findByMatricNo(matricNo)
//                .flatMap(voteRepo::findByMatricNo);
//    }

    @Override
    public Vote castVote(Vote vote, String matricNo, String electionName, String candidateFirstName, String candidateLastName) {
        // 1. Find the student by matric number
        Student student = studentRepo.findByMatricNo(matricNo)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with matric: " + matricNo));

        // 2. Find the election by title
        Election election = electionRepo.findByElectionName(electionName)
                .orElseThrow(() -> new IllegalArgumentException("Election not found with the name: " + electionName));

        // 3. Find the candidate by name
        Candidate candidate = candidateRepo.findByName(candidateFirstName, candidateLastName)
                .orElseThrow(() -> new IllegalArgumentException("Candidate not found with name: " + candidateFirstName + candidateLastName));

        // 4. For MVP, just log
        System.out.println(student.getMatricNo() +
                " voted for candidate " + candidate.getStudent().getFirstName() + candidate.getStudent().getLastName() +
                " in election " + election.getName());

        return voteRepo.save(vote);
    }

    @Override
    public List<Vote> findByElection(Long electionId) {
        return voteRepo.findByElectionId(electionId);
    }

//    @Override
//    public Optional<Vote> updateVote(String matricNo, Vote updatedVote) {
//        return VoteRepo.findByMatricNo(matricNo)
//                .orElseThrow(() -> new IllegalArgumentException("Student not found with matric: " + matricNo));
//    }

    @Override
    public void deleteVote(String matricNo) {

    }
}
