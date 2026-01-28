package it.univr.track.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class DeviceWebController {

    // Provisioning di un nuovo device (QR-code?)
    @RequestMapping("/web/provision")
    public String provision() {
        return "provision";
    }

    // Decommissioning di un device vecchio
    @RequestMapping("/web/decommission")
    public String decommission() {
        return "decommission";
    }

    // Lista device
    @RequestMapping("/web/devices")
    public String devices() {
        return "devices";
    }

    // Visualizza configurazione device
    @RequestMapping("/web/configDevice")
    public String configDevice() {
        return "configDevice";
    }

    // Modifica configurazione device
    @RequestMapping("/web/editConfigDevice")
    public String editConfigDevice() {
        return "editConfigDevice";
    }

    // Invia configurazione al device
    @RequestMapping("/web/sendConfigDevice")
    public String sendConfigDevice() {
        return "sendConfigDevice";
    }

}
