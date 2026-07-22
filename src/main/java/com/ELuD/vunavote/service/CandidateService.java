package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Candidate;

import java.util.List;
import java.util.Optional;

public interface CandidateService {
    Candidate addCandidate(Candidate candidate);

    Optional<Candidate> findByStudentMatric(String matricNo);

    List<Candidate> findByElection(Long electionId);

    Candidate updateCandidate(String matricNo, Candidate updatedCandidate);

    void deleteCandidate(String matricNo);

    void disqualifyCandidate(String matricNo);
}

