package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Candidate;

import java.util.List;
import java.util.Optional;

public interface CandidateService {
    Candidate addCandidate(Candidate candidate);

    Optional<Candidate> findByStudentMatric(String matricNo);

    List<Candidate> findByElection(Long electionId);


    Optional<Candidate> getCandidateByName (String firstName, String lastName);

//    Candidate updateCandidate(String matricNo, Candidate updatedCandidate);

    void deleteCandidate(String matricNo);
}

