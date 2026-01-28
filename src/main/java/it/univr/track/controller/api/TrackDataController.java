package it.univr.track.controller.api;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import it.univr.track.entity.*;

@Controller
public class TrackDataController {

    // Scrive nuovi dati
    @PostMapping("/api/trackdata")
    public boolean writeData() {
        return true;
    }

    // Legge i dati
    @GetMapping("/api/trackdata")
    public TrackData readData() {
        return new TrackData();
    }

}
