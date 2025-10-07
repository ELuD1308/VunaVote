package com.ELuD.vunavote.controller;

import com.ELuD.vunavote.entity.Election;
import com.ELuD.vunavote.entity.Student;
import com.ELuD.vunavote.entity.Vote;
import com.ELuD.vunavote.service.ElectionServiceImpl;
import com.ELuD.vunavote.service.StudentService;
import com.ELuD.vunavote.service.VoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/VVote/students")
@RequiredArgsConstructor
public class StudentController {

    private final ElectionServiceImpl electionService;
    private final StudentService studentService;
    private final VoteService voteService;

    // ✅ View your profile
    @GetMapping("/me/{matricNo}")
    public ResponseEntity<Student> getProfile(@PathVariable String matricNo) {
        Student student = studentService.findByMatricNo(matricNo)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
        return ResponseEntity.ok(student);
    }

    // ✅ List all elections available for this student
    @GetMapping("/{matricNo}/elections")
    public ResponseEntity<List<Election>> getElections(@PathVariable String matricNo) {
        Student student = studentService.findByMatricNo(matricNo)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with matric: " + matricNo));

        // Fetch elections that are either GENERAL or belong to the student's department
        List<Election> elections = electionService.findByDepartmentOrGeneral(student.getDepartment().getId());

        return ResponseEntity.ok(elections);
    }


//    // ✅ List all elections available for this student
//    @GetMapping("/{matricNo}/elections")
//    public ResponseEntity<List<String>> getElections(@PathVariable String matricNo) {
//        // For MVP: just return dummy election names
//        // Later: connect to ElectionService filtering by department + type
//        return ResponseEntity.ok(List.of("General Election 2025", "Departmental Election - Software Eng."));
//    }

    // ✅ Cast a vote
    @PostMapping("/{matricNo}/vote/{electionName}")
    public ResponseEntity<String> vote(
            @PathVariable String matricNo,
            @PathVariable String electionName,
            @RequestParam String candidateFirstName,
            @RequestParam String candidateLastName,
            @RequestParam Vote vote){

        voteService.castVote(vote, matricNo, electionName, candidateFirstName, candidateLastName);
        return ResponseEntity.ok("Vote successfully cast");
    }
}
