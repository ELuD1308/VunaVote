package com.ELuD.vunavote.controller;

import com.ELuD.vunavote.entity.Election;
import com.ELuD.vunavote.service.ElectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/elections")
@RequiredArgsConstructor
public class ElectionController {
    private  final ElectionService electionService;

    public Election createElection (@RequestBody Election election){
        return electionService.createElection(election);
    }

    @GetMapping("/election/{departmentId}")
    public List<Election> findElectionByDepartmentId (@PathVariable Long departmentId){
        return electionService.findByDepartmentId(departmentId);
    }

    @GetMapping("/election/{type}")
    public List<Election> findElectionByType (@PathVariable String type){
        return electionService.findByType(type);
    }
}

