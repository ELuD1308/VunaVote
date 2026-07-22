package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Vote;

import java.util.List;

public interface VoteService {
    Vote castVote(String matricNo, String electionName, String candidateFirstName, String candidateLastName);

//    Optional<Vote> findByStudentMatric(String matricNo);

    List<Vote> findByElection(Long electionId);

    List<Vote> getVotesByStudent(String matricNo);

    List<Vote> getVotesByElection(Long electionId);

//    Map<String, Long> countVotesByCandidate(Long electionId);
}
