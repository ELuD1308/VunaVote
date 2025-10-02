package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Vote;

import java.util.List;

public interface VoteService {
    Vote castVote(Vote vote, String matricNo, String electionName, String candidateFirstName, String candidateLastName);

//    Optional<Vote> findByStudentMatric(String matricNo);

    List<Vote> findByElection(Long electionId);

//    Optional<Vote> updateVote(String matricNo, Vote updatedVote);

    void deleteVote(String matricNo);
}
