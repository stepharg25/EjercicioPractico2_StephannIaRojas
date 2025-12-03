package controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProfesorController {

    @GetMapping("/profesor/reportes")
    public String reportes(Model model) {
        model.addAttribute("titulo", "Reportes - Profesor");
        model.addAttribute("content", "profesor/reportes :: content");
        return "layout/base";
    }
}
