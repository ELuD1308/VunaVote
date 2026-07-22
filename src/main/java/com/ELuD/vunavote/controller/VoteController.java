package com.ELuD.vunavote.controller;

import com.ELuD.vunavote.entity.Vote;
import com.ELuD.vunavote.service.VoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/votes")
public class VoteController {

    private final VoteService voteService;

    public VoteController(VoteService voteService) {
        this.voteService = voteService;
    }

    // Cast a new vote
    @PostMapping("/cast")
    public ResponseEntity<Vote> castVote(
            @RequestParam String matricNo,
            @RequestParam String candidateFirstName,
            @RequestParam String candidateLastName,
            @RequestParam String electionName) {

        Vote vote = voteService.castVote(matricNo, electionName, candidateFirstName, candidateLastName);
        return ResponseEntity.ok(vote);
    }

    // Get all votes for an election
    @GetMapping("/election/{electionId}")
    public ResponseEntity<List<Vote>> getVotesByElection(@PathVariable Long electionId) {
        List<Vote> votes = voteService.getVotesByElection(electionId);
        return ResponseEntity.ok(votes);
    }

    // Get results (who has how many votes)
//    @GetMapping("/results/{electionId}")
//    public ResponseEntity<Map<String, Long>> getResults(@PathVariable Long electionId) {
//        Map<String, Long> results = voteService.countVotesByCandidate(electionId);
//        return ResponseEntity.ok(results);
//    }
}
