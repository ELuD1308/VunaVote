package com.ELuD.vunavote.controller;

import com.ELuD.vunavote.entity.Candidate;
import com.ELuD.vunavote.service.CandidateService;
import com.ELuD.vunavote.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidate")
@RequiredArgsConstructor
public class CandidateController {

    private final CandidateService candidateService;
    private final StudentService studentService;

    public CandidateController(StudentService studentService, CandidateService candidateService) {
        this.studentService = studentService;
        this.candidateService = candidateService;
    }

    // Add a new candidate
    @PostMapping("/new")
    public ResponseEntity<Candidate> addCandidate(@RequestBody Candidate candidate) {
        return ResponseEntity.ok(candidateService.addCandidate(candidate));
    }

    // Get all candidates in a particular election
    @GetMapping("/by-election/{electionId}")
    public ResponseEntity<List<Candidate>> getCandidatesByElection(@PathVariable Long electionId) {
        return ResponseEntity.ok(candidateService.findByElection(electionId));
    }

    // Get a candidate by their student matric number
    @GetMapping("/student/{matricNo}")
    public ResponseEntity<Candidate> getCandidateByMatric(@PathVariable String matricNo) {
        return candidateService.findByStudentMatric(matricNo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete a candidate (by matric number)
    @DeleteMapping("/{matricNo}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable String matricNo) {
        candidateService.deleteCandidate(matricNo);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/disqualify")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> disqualify(@PathVariable String matricNo) {
        candidateService.disqualifyCandidate(matricNo);
        return ResponseEntity.ok("Candidate has been successfully disqualified.");
    }
}
