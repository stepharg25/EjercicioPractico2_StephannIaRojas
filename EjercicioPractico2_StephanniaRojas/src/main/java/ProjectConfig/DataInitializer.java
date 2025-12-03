package ProjectConfig;

import domain.Rol;
import domain.Usuario;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import repository.RolRepository;
import repository.UsuarioRepository;

import java.time.LocalDateTime;

@Configuration
public class DataInitializer {

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner loadData(RolRepository rolRepository, UsuarioRepository usuarioRepository) {
        return args -> {
            if (rolRepository.count() == 0) {
                Rol admin = new Rol(); admin.setNombre("ADMIN"); admin.setDescripcion("Administrador");
                Rol profesor = new Rol(); profesor.setNombre("PROFESOR"); profesor.setDescripcion("Profesor");
                Rol estudiante = new Rol(); estudiante.setNombre("ESTUDIANTE"); estudiante.setDescripcion("Estudiante");
                rolRepository.save(admin);
                rolRepository.save(profesor);
                rolRepository.save(estudiante);
            }

            if (usuarioRepository.count() == 0) {
                Rol adminRol = rolRepository.findByNombre("ADMIN").orElse(null);
                if (adminRol != null) {
                    Usuario admin = new Usuario();
                    admin.setNombre("Admin");
                    admin.setApellido("Sistema");
                    admin.setEmail("admin@correo.com");
                    admin.setPassword(passwordEncoder.encode("12345"));
                    admin.setActivo(true);
                    admin.setRol(adminRol);
                    admin.setFechaCreacion(LocalDateTime.now());
                    usuarioRepository.save(admin);
                }
            }
        };
    }
}
