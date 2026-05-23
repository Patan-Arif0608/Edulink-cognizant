package com.edulink.complianceservice.controller;

import com.edulink.complianceservice.dto.ReportDto;
import com.edulink.complianceservice.dto.RuleDto;

import com.edulink.complianceservice.entity.Regulator;
import com.edulink.complianceservice.entity.Rule;
import com.edulink.complianceservice.service.BoardService;
import com.edulink.complianceservice.service.ComplianceService;
import com.edulink.complianceservice.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.*;


@RestController
@RequestMapping("/board")
public class BoardController {
    @Autowired
    private JwtUtil jwtUtil;


    @Autowired
    private BoardService boardService;

    @Autowired
    private ComplianceService complianceService;

    @GetMapping("/allRules")
    public ResponseEntity<List<Rule>> allRules(){
        return ResponseEntity.ok(boardService.getRules());
    }

    @GetMapping("/usersStatus")
    public ResponseEntity<Map<String,Integer>> getUsers(){
        return ResponseEntity.ok(boardService.getUsers());
    }

    @GetMapping("/reports")
    public ResponseEntity<ReportDto> getReports(){
        return ResponseEntity.ok(boardService.getReport());
    }

    @PostMapping("/rule-create")
    @PreAuthorize("hasRole('EDUCATION_BOARD_OFFICER')")
    public ResponseEntity<Rule> ruleCreate(@RequestBody RuleDto ruleDto){
        return ResponseEntity.ok(boardService.rulesCreate(ruleDto));
    }

    @PostMapping("/rule-review")
    @PreAuthorize("hasRole('EDUCATION_BOARD_OFFICER')")
    public ResponseEntity<Rule> ruleReview(@RequestBody RuleDto ruleDto){
//        return ResponseEntity.ok("ok");
        return ResponseEntity.ok(boardService.ruleReview(ruleDto));
    }

    @DeleteMapping("/rule-delete/{id}")
    @PreAuthorize("hasRole('EDUCATION_BOARD_OFFICER')")
    public ResponseEntity<String> ruleDelete(@PathVariable(name="id") Long id){
        System.out.println("id = "+id);
        return ResponseEntity.ok(boardService.ruleDelete(id));
    }

    @GetMapping("/getRegulatorReviewById/{id}")
    public ResponseEntity<Regulator> getRegulatorReviewById(@PathVariable("id") Long id){
        System.out.println("I am in");
        return ResponseEntity.ok(boardService.getRegulatorReviewById(id));
    }

    @PutMapping("/ruleActivate/{ruleId}/{active}")
    @PreAuthorize("hasRole('EDUCATION_BOARD_OFFICER')")
    public ResponseEntity<Rule> ruleActivate(@PathVariable Long ruleId,@PathVariable boolean active){
        return  ResponseEntity.ok(boardService.activeRule(ruleId,active));
    }

}
