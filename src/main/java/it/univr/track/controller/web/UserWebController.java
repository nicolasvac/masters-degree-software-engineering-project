package it.univr.track.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserWebController {
    @RequestMapping("/")
    public String login(){
        return "redirect:/profile";
    }

    // Crea account utente
    @RequestMapping("/singUp")
    public String singUp() {
        return "singUp";
    }

    // Autenticazione (utenti)
    @RequestMapping("/singIn")
    public String singIn() {
        return "singIn";
    }

    // Modifica profilo utente
    @RequestMapping("/profile")
    public String profile() {
        return "profile";
    }

}
