package com.ELuD.vunavote.controller;

import com.ELuD.vunavote.entity.Candidate;
import com.ELuD.vunavote.service.CandidateService;
import com.ELuD.vunavote.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/candidate")
@RequiredArgsConstructor
public class CandidateController {
    private final StudentService studentService;
    private final CandidateService candidateService;

    @PostMapping("/new-candidate")
    public Candidate addCandidate (Candidate candidate){
        return candidateService.addCandidate(candidate);
    }

    @GetMapping("/election/{firstName} {lastName}")
    public Optional<Candidate> getCandidatesByName(@PathVariable String firstName, @PathVariable String lastName) {
        return candidateService.getCandidateByName(firstName, lastName);
    }

    @GetMapping("/election/{electionId}")
    public List<Candidate> getCandidatesByElection(@PathVariable Long electionId) {
        return candidateService.findByElection(electionId);
    }

    @DeleteMapping("/{matricNo}")
    public String deleteCandidate(@PathVariable String matricNo) {
        candidateService.deleteCandidate(matricNo);
        return "Candidate removed";
    }
}
