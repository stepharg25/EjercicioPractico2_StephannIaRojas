package controllers;

import domain.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import repository.UsuarioRepository;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class ConsultasController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/consultas")
    public String consultas(Model model,
                            @RequestParam(required = false) String q,
                            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
                            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta) {


        List<Usuario> profesores = usuarioRepository.findByRolNombre("PROFESOR");


        if (desde == null) {
            desde = LocalDateTime.now().minusMonths(1);
        }
        if (hasta == null) {
            hasta = LocalDateTime.now();
        }
        List<Usuario> porFecha = usuarioRepository.findByFechaCreacionBetween(desde, hasta);


        List<Usuario> porCoincidencia = q != null && !q.isBlank()
                ? usuarioRepository.findByNombreContainingIgnoreCaseOrEmailContainingIgnoreCase(q, q)
                : List.of();

        long activos = usuarioRepository.countByActivoTrue();
        long totales = usuarioRepository.count();
        long inactivos = totales - activos;

        List<Usuario> ordenados = usuarioRepository.findAllByOrderByFechaCreacionDesc();

        model.addAttribute("profesores", profesores);
        model.addAttribute("porFecha", porFecha);
        model.addAttribute("porCoincidencia", porCoincidencia);
        model.addAttribute("activos", activos);
        model.addAttribute("inactivos", inactivos);
        model.addAttribute("ordenados", ordenados);
        model.addAttribute("titulo", "Consultas Avanzadas");
        model.addAttribute("content", "consultas :: content");
        return "layout/base";
    }
}
