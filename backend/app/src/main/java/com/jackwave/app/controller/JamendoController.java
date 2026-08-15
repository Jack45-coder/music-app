package com.jackwave.app.controller;

import com.jackwave.app.dto.JamendoResponse;
import com.jackwave.app.service.JamendoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/jamendo")
public class JamendoController {
    private final JamendoService jamendoService;

    public JamendoController(JamendoService jamendoService) {
        this.jamendoService = jamendoService;
    }

    @GetMapping
    public JamendoResponse getTracks(){
        return jamendoService.getTracks();
    }
}
