package com.ELuD.vunavote.repository;

import com.ELuD.vunavote.entity.Election;
import com.ELuD.vunavote.entity.Student;
import com.ELuD.vunavote.entity.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VoteRepo extends JpaRepository<Vote, Long> {
    List<Vote> findByElectionId(Long electionId);

    boolean existsByStudentAndElection(Student student, Election election);

    List<Vote> findAllByStudent(Student student);

    List<Vote> findByStudentId(Long id);
}
