package com.ELuD.vunavote.controller;

import com.ELuD.vunavote.entity.*;
import com.ELuD.vunavote.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/staff")
public class StaffController {

    private final ElectionService electionService;
    private final DepartmentService departmentService;
    private final CandidateService candidateService;
    private final StudentService studentService;
    private final PositionService positionService;
    private final StaffService staffService;

    public StaffController(ElectionService electionService, DepartmentService departmentService, CandidateService candidateService, StudentService studentService, PositionService positionService, StaffService staffService) {
        this.electionService = electionService;
        this.departmentService = departmentService;
        this.candidateService = candidateService;
        this.studentService = studentService;
        this.positionService = positionService;
        this.staffService = staffService;
    }

    // 1️⃣ Render the "Create Election" form
    @GetMapping("/elections/create")
    public String showCreateElectionForm(Model model) {
        model.addAttribute("election", new Election());
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "create-election"; // ✅ maps to create-election.html
    }

    // 2️⃣ Process the "Create Election" form submission
    @PostMapping("/elections/create")
    public String createElection(@ModelAttribute("election") Election election) {
        electionService.createElection(election);
        return "redirect:/staff/elections/manage";
    }


    // 3️⃣ View & manage elections
    @GetMapping("/elections/manage")
    public String manageElections(Model model) {
        List<Election> elections = electionService.getAllElections();
        model.addAttribute("elections", elections);
        return "manage-election";
    }

    // 4️⃣ Start an election
    @PostMapping("/elections/start/{id}")
    public String startElection(@PathVariable Long id, @RequestParam String staffId) {
        staffService.startElection(id, staffId);
        return "redirect:/staff/elections/manage";
    }

    // 5️⃣ End an election
    @PostMapping("/elections/end/{id}")
    public String endElection(@PathVariable Long id, @RequestParam String staffId) {
        staffService.endElection(id, staffId);
        return "redirect:/staff/elections/manage";
    }


    // 6️⃣ Render the "Assign Candidate" form
    @GetMapping("/candidates/assign")
    public String showAssignCandidateForm(Model model) {
        model.addAttribute("candidate", new Candidate());
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("positions", positionService.getAllPositions());
        model.addAttribute("elections", electionService.getAllElections());
        return "assign-candidate"; // ✅ maps to assign-candidate.html
    }

    // 7️⃣ Process the "Assign Candidate" form
    @PostMapping("/candidates/assign")
    public String assignCandidate(@ModelAttribute("candidate") Candidate candidate) {
        candidateService.addCandidate(candidate);
        return "redirect:/staff/elections/manage";
    }

    @GetMapping("/dashboard/{staffId}")
    public String showDashboard(@PathVariable String staffId, Model model) {
        model.addAttribute("staff", staffService.getStaffById(staffId));
        model.addAttribute("elections", electionService.getAllElections());
        return "staff-dashboard";
    }

}
