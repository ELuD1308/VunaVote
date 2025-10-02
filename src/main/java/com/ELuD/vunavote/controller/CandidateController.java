package com.ELuD.vunavote.controller;

import com.ELuD.vunavote.entity.Candidate;
import com.ELuD.vunavote.service.CandidateService;
import com.ELuD.vunavote.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
