package com.ELuD.vunavote.repository;

import com.ELuD.vunavote.entity.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VoteRepo extends JpaRepository<Vote, Long> {
    List<Vote> findByElectionId(Long electionId);

    List<Vote> findByCandidateId(Long candidateId);

    Optional<Vote> findByMatricNo(String matricNo);

    boolean existsByStudentIdAndElectionId(Long studentId, Long electionId);
    // to prevent double voting
}
