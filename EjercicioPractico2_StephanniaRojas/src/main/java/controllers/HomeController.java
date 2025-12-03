package EjercicioPractico2_StephanniaRG.main.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
    
    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }
    
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        // Si no hay rol en sesión, establecer uno por defecto (ADMIN)
        if (session.getAttribute("userRole") == null) {
            session.setAttribute("userRole", "ADMIN");
            session.setAttribute("userEmail", "admin@correo.com");
        }
        
        model.addAttribute("titulo", "Dashboard");
        return "dashboard";
    }
    
    @GetMapping("/cambiar-rol")
    public String cambiarRol(@RequestParam String rol, HttpSession session) {
        session.setAttribute("userRole", rol);
        return "redirect:/dashboard";
    }
    
    @GetMapping("/login")  
    public String login() {
        return "redirect:/dashboard";
    }
}