package it.univr.track.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class DashboardWebController {

    // Dashboard dei device sulla mappa
    @RequestMapping("/dashboard/map")
    public String map() {
        return "map";
    }

    // Visualizza lo stato di tutti i device
    @RequestMapping("/dashboard/devices")
    public String devices() {
        return "devices";
    }

    // Visualizza lo stato di tutte le spedizioni
    @RequestMapping("/dashboard/shipments")
    public String shipments() {
        return "shipments";
    }

    // Visualizza lo stato di una singola spedizione
    @RequestMapping("/dashboard/shipment")
    public String shipment() {
        return "shipment";
    }


}
