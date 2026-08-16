package com.jackwave.app.controller;

import com.jackwave.app.dto.JamendoResponse;
import com.jackwave.app.service.JamendoService;
import com.jackwave.app.service.SongImportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/jamendo")
public class JamendoController {
    private final JamendoService jamendoService;
    private final SongImportService songImportService;

    public JamendoController(JamendoService jamendoService, SongImportService songImportService) {
        this.jamendoService = jamendoService;
        this.songImportService = songImportService;
    }

    @GetMapping("/tracks")
    public JamendoResponse getTracks(){
        return jamendoService.getTracks();
    }

    @PostMapping("/import")
    public String importSongs() {

        int count = songImportService.importSongs();

        return count + " songs imported successfully";
    }
}
