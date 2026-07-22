package com.ELuD.vunavote.controller;

import com.ELuD.vunavote.entity.Election;
import com.ELuD.vunavote.service.ElectionService;
import com.ELuD.vunavote.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/elections")
public class ElectionController {

    private final ElectionService electionService;
    private final StaffService staffService;

    public ElectionController(ElectionService electionService, StaffService staffService) {
        this.electionService = electionService;
        this.staffService = staffService;
    }

    // Show create election form
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("election", new Election());
        return "create-election";
    }

    // Handle form submission
    @PostMapping("/create")
    public String createElection(@ModelAttribute Election election) {
        electionService.createElection(election);
        return "redirect:/elections/manage";
    }

    // Show all elections
    @GetMapping("/manage")
    public String showAllElections(Model model) {
        model.addAttribute("elections", electionService.getAllElections());
        return "manage-election";
    }

    // Start an election
    @PostMapping("/{id}/start")
    public String startElection(@PathVariable Long id, @RequestParam String staffId) {
        staffService.startElection(id, staffId);
        return "redirect:/elections/manage";
    }

    // End an election
    @PostMapping("/{id}/end")
    public String endElection(@PathVariable Long id, @RequestParam String staffId) {
        staffService.endElection(id, staffId);
        return "redirect:/elections/manage";
    }
}
