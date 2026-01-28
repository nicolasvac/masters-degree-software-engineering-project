package it.univr.track.controller.api;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import it.univr.track.entity.*;

@Controller
public class DeviceController {

    // Aggiunge un nuovo device
    @PostMapping("/api/device")
    public boolean addDevice() {
        return true;
    }

    // Legge la configurazione del device
    @GetMapping("/api/device/{deviceId}")
    public Device readDeviceConfig(@PathVariable("deviceId") Long id) {
        return new Device();
    }

    // Aggiorna la configurazione del device
    @PutMapping("/api/device")
    public boolean editDevice() {
        return true;
    }

    // Decommissiona un device
    @DeleteMapping("/api/device")
    public boolean deleteDevice() {
        return true;
    }

    // Lista tutti i device visibili per questo utente
    @GetMapping("/api/devices")
    public Device[] devices() {
        return new Device[0];
    }


}