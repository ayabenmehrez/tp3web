package com.novastack.promptpulse.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.novastack.promptpulse.dto.EngineerResponse;
import com.novastack.promptpulse.service.EngineerService;

@RestController
@RequestMapping("/api/engineers")
public class EngineerController {

    private final EngineerService engineerService;

    public EngineerController(EngineerService engineerService) {
        this.engineerService = engineerService;
    }

    @GetMapping
    public List<EngineerResponse> getAllEngineers() {
        return engineerService.getAllEngineers();
    }
}