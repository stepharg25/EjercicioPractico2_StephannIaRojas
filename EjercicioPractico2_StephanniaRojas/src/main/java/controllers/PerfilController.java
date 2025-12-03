package controllers;

import domain.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ProjectConfig.CustomUserDetails;
import service.UsuarioService;

@Controller
public class PerfilController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/perfil")
    public String perfil(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        if (userDetails == null) {
            return "redirect:/login";
        }

        Usuario usuario = usuarioService.obtenerPorId(userDetails.getUsuario().getId()).orElse(null);
        model.addAttribute("usuario", usuario);
        model.addAttribute("titulo", "Mi Perfil");
        model.addAttribute("content", "perfil :: content");
        return "layout/base";
    }
}
