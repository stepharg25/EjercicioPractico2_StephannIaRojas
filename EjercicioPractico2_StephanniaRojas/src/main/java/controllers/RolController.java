package controllers;

import domain.Rol;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import repository.RolRepository;

import java.util.List;

@Controller
@RequestMapping("/admin/roles")
public class RolController {

    @Autowired
    private RolRepository rolRepository;

    @GetMapping
    public String listarRoles(Model model) {
        List<Rol> roles = rolRepository.findAll();
        model.addAttribute("roles", roles);
        model.addAttribute("titulo", "Gestión de Roles");
        model.addAttribute("content", "admin/roles/listar :: content");
        return "layout/base";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("rol", new Rol());
        model.addAttribute("titulo", "Crear Rol");
        model.addAttribute("modo", "crear");
        model.addAttribute("content", "admin/roles/formulario :: content");
        return "layout/base";
    }

    @PostMapping("/guardar")
    public String guardarRol(@ModelAttribute Rol rol, RedirectAttributes redirectAttributes) {
        if (rol.getNombre() == null || rol.getNombre().isBlank()) {
            redirectAttributes.addFlashAttribute("error", "El nombre del rol es obligatorio.");
            return "redirect:/admin/roles/nuevo";
        }

        if (rol.getId() == null && rolRepository.existsByNombre(rol.getNombre())) {
            redirectAttributes.addFlashAttribute("error", "Ya existe un rol con ese nombre.");
            return "redirect:/admin/roles/nuevo";
        }

        rolRepository.save(rol);
        redirectAttributes.addFlashAttribute("success", "Rol guardado exitosamente.");
        return "redirect:/admin/roles";
    }

    @GetMapping("/editar/{id}")
    public String editarRol(@PathVariable Long id, Model model) {
        Rol rol = rolRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Rol no encontrado"));
        model.addAttribute("rol", rol);
        model.addAttribute("titulo", "Editar Rol");
        model.addAttribute("modo", "editar");
        model.addAttribute("content", "admin/roles/formulario :: content");
        return "layout/base";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarRol(@PathVariable Long id, @ModelAttribute Rol rol, RedirectAttributes redirectAttributes) {
        Rol existente = rolRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Rol no encontrado"));
        existente.setNombre(rol.getNombre());
        existente.setDescripcion(rol.getDescripcion());
        rolRepository.save(existente);
        redirectAttributes.addFlashAttribute("success", "Rol actualizado exitosamente.");
        return "redirect:/admin/roles";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarRol(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            rolRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Rol eliminado exitosamente.");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("error", "No se pudo eliminar el rol: " + ex.getMessage());
        }

        return "redirect:/admin/roles";
    }

    @GetMapping("/detalle/{id}")
    public String detalleRol(@PathVariable Long id, Model model) {
        Rol rol = rolRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Rol no encontrado"));
        model.addAttribute("rol", rol);
        model.addAttribute("titulo", "Detalle de Rol");
        model.addAttribute("content", "admin/roles/detalle :: content");
        return "layout/base";
    }
}
