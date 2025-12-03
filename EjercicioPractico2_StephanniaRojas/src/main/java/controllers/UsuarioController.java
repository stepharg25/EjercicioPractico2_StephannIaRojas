package controllers;

import domain.Usuario;
import service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin/usuarios")
public class UsuarioController {
    
    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public String listarUsuarios(Model model) {
        List<Usuario> usuarios = usuarioService.listarTodos();
        model.addAttribute("usuarios", usuarios);
        model.addAttribute("titulo", "Gestión de Usuarios");
        model.addAttribute("content", "admin/usuarios/listar :: content");
        return "layout/base";
    }
    
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        Usuario usuario = new Usuario();
        usuario.setActivo(true);
        
        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", usuarioService.listarRoles());
        model.addAttribute("titulo", "Crear Nuevo Usuario");
        model.addAttribute("modo", "crear");
        
        model.addAttribute("content", "admin/usuarios/formulario :: content");
        return "layout/base";
    }
    
    // Guardar nuevo usuario
    @PostMapping("/guardar")
    public String guardarUsuario(@ModelAttribute Usuario usuario, 
                                 RedirectAttributes redirectAttributes) {
        
        // Validar email único
        if (usuarioService.existeEmail(usuario.getEmail())) {
            redirectAttributes.addFlashAttribute("error", 
                "El email " + usuario.getEmail() + " ya está registrado.");
            return "redirect:/admin/usuarios/nuevo";
        }
        
        usuarioService.guardar(usuario);
        redirectAttributes.addFlashAttribute("success", 
            "Usuario creado exitosamente.");
        
        return "redirect:/admin/usuarios";
    }
    

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioService.obtenerPorId(id)
            .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        
        // No enviar la contraseña al formulario por seguridad
        usuario.setPassword(null);
        
        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", usuarioService.listarRoles());
        model.addAttribute("titulo", "Editar Usuario");
        model.addAttribute("modo", "editar");
        
        model.addAttribute("content", "admin/usuarios/formulario :: content");
        return "layout/base";
    }
    
    // Actualizar usuario
    @PostMapping("/actualizar/{id}")
    public String actualizarUsuario(@PathVariable Long id, 
                                    @ModelAttribute Usuario usuario,
                                    RedirectAttributes redirectAttributes) {
        
        // Validar email único (excluyendo el usuario actual)
        if (usuarioService.existeEmail(usuario.getEmail(), id)) {
            redirectAttributes.addFlashAttribute("error", 
                "El email " + usuario.getEmail() + " ya está registrado por otro usuario.");
            return "redirect:/admin/usuarios/editar/" + id;
        }
        
        // Mantener el ID
        usuario.setId(id);
        usuarioService.guardar(usuario);
        
        redirectAttributes.addFlashAttribute("success", 
            "Usuario actualizado exitosamente.");
        
        return "redirect:/admin/usuarios";
    }
    
    // Eliminar usuario
    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id, 
                                  RedirectAttributes redirectAttributes) {
        usuarioService.eliminar(id);
        redirectAttributes.addFlashAttribute("success", 
            "Usuario eliminado exitosamente.");
        
        return "redirect:/admin/usuarios";
    }
    
    // Ver detalle de usuario
    @GetMapping("/detalle/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioService.obtenerPorId(id)
            .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        
        model.addAttribute("usuario", usuario);
        model.addAttribute("titulo", "Detalle de Usuario");
        
        model.addAttribute("content", "admin/usuarios/detalle :: content");
        return "layout/base";
    }
}