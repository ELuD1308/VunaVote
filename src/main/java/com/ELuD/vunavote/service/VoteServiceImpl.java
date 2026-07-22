//package com.ELuD.vunavote.service;
//
//import com.ELuD.vunavote.entity.Candidate;
//import com.ELuD.vunavote.entity.Election;
//import com.ELuD.vunavote.entity.Student;
//import com.ELuD.vunavote.entity.Vote;
//import com.ELuD.vunavote.repository.CandidateRepo;
//import com.ELuD.vunavote.repository.ElectionRepo;
//import com.ELuD.vunavote.repository.StudentRepo;
//import com.ELuD.vunavote.repository.VoteRepo;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class VoteServiceImpl implements VoteService{
//    VoteRepo voteRepo;
//    StudentRepo studentRepo;
//    ElectionRepo electionRepo;
//    CandidateRepo candidateRepo;
//
//    public VoteServiceImpl(VoteRepo voteRepo, StudentRepo studentRepo, ElectionRepo electionRepo, CandidateRepo candidateRepo) {
//        this.voteRepo = voteRepo;
//        this.studentRepo = studentRepo;
//        this.electionRepo = electionRepo;
//        this.candidateRepo = candidateRepo;
//    }
//
//    //    @Override
////    public Optional<Vote> findByStudentMatric(String matricNo) {
////        return studentRepo.findByMatricNo(matricNo)
////                .flatMap(voteRepo::findByMatricNo);
////    }
//
//    @Override
//    public Vote castVote(String matricNo, String title, String candidateFirstName, String candidateLastName) {
//        // 1. Find the student by matric number
//        Student student = studentRepo.findByMatricNo(matricNo)
//                .orElseThrow(() -> new IllegalArgumentException("Student not found with matric: " + matricNo));
//
//        // 2. Find the election by title
//        Election election = electionRepo.findByTitle(title)
//                .orElseThrow(() -> new IllegalArgumentException("Election not found with the name: " + title));
//
//        // 3. Find the candidate by name
//        Candidate candidate = candidateRepo.findByStudentId(student.getId())
//                .orElseThrow(() -> new IllegalArgumentException("Candidate not found with name: " + candidateFirstName + candidateLastName));
//
//        // ✅ Check if this student already voted in this election
//        boolean alreadyVoted = voteRepo.existsByStudentAndElection(student, election);
//        if (alreadyVoted) {
//            throw new RuntimeException("You have already voted in this election!");
//        }
//
//        Vote vote = new Vote();
//        vote.setStudent(student);
//        vote.setCandidate(candidate);
//        vote.setElection(election);
//        return voteRepo.save(vote);
//    }
//
//    @Override
//    public List<Vote> findByElection(Long electionId) {
//        return voteRepo.findByElectionId(electionId);
//    }
//
//    @Override
//    public Vote getVotesByStudent(String matricNo) {
//        return null;
//    }
//
//    @Override
//    public List<Vote> getVotesByElection(Long electionId) {
//        return List.of();
//    }
////    @Override
////    public Optional<Vote> updateVote(String matricNo, Vote updatedVote) {
////        return VoteRepo.findByMatricNo(matricNo)
////                .orElseThrow(() -> new IllegalArgumentException("Student not found with matric: " + matricNo));
////    }
//
////    @Override
////    public Map<String, Long> countVotesByCandidate(Long electionId) {
////            List<Vote> votes = voteRepo.findByElectionId(electionId);
////
////            // ✅ Count votes for each candidate name
////            return votes.stream()
////                    .collect(Collectors.groupingBy(
////                            v -> v.getCandidate().getStudent().getFirstName()
////                            Collectors.counting()
////                    ));
////        }
//}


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
public class VoteServiceImpl implements VoteService {

    private final VoteRepo voteRepo;
    private final StudentRepo studentRepo;
    private final ElectionRepo electionRepo;
    private final CandidateRepo candidateRepo;

    public VoteServiceImpl(VoteRepo voteRepo, StudentRepo studentRepo, ElectionRepo electionRepo, CandidateRepo candidateRepo) {
        this.voteRepo = voteRepo;
        this.studentRepo = studentRepo;
        this.electionRepo = electionRepo;
        this.candidateRepo = candidateRepo;
    }

    @Override
    public Vote castVote(String matricNo, String electionTitle, String candidateFirstName, String candidateLastName) {

        // 1️⃣ Find the student
        Student student = studentRepo.findByMatricNo(matricNo)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + matricNo));

        // 2️⃣ Find the election
        Election election = electionRepo.findByTitle(electionTitle)
                .orElseThrow(() -> new IllegalArgumentException("Election not found: " + electionTitle));

        // 3️⃣ Find the candidate (mapped from the student)
        Candidate candidate = candidateRepo.findByStudentId(student.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Candidate not found for student: " + student.getFirstName() + " " + student.getLastName()));

        // 4️⃣ Check if the student already voted
        if (voteRepo.existsByStudentAndElection(student, election)) {
            throw new RuntimeException("You have already voted in this election!");
        }

        // 5️⃣ Save the vote
        Vote vote = new Vote();
        vote.setStudent(student);
        vote.setElection(election);
        vote.setCandidate(candidate);

        return voteRepo.save(vote);
    }

    @Override
    public List<Vote> findByElection(Long electionId) {
        return voteRepo.findByElectionId(electionId);
    }

    @Override
    public List<Vote> getVotesByStudent(String matricNo) {
        Student student = studentRepo.findByMatricNo(matricNo)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + matricNo));

        return voteRepo.findByStudentId(student.getId());
    }

    @Override
    public List<Vote> getVotesByElection(Long electionId) {
        return voteRepo.findByElectionId(electionId);
    }
}
