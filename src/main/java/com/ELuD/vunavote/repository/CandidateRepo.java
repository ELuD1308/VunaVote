package com.ELuD.vunavote.repository;

import com.ELuD.vunavote.entity.Candidate;
import com.ELuD.vunavote.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CandidateRepo extends JpaRepository<Candidate, Long> {
    Optional<Candidate> findByName(String firstName, String lastName);

    List<Candidate> findByElectionId(Long electionId);

    Optional<Candidate> findByStudent(Student student);


}
