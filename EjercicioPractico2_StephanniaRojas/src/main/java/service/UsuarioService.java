package service;

import domain.Rol;
import domain.Usuario;
import repository.RolRepository;
import repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private RolRepository rolRepository;
    
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    
    
    // CRUD methods
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }
    
    public Optional<Usuario> obtenerPorId(Long id) {
        return usuarioRepository.findById(id);
    }
    
    public Usuario guardar(Usuario usuario) {
   
        if (usuario.getId() == null) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        } else {

            Usuario usuarioExistente = usuarioRepository.findById(usuario.getId()).orElse(null);
            if (usuarioExistente != null && usuario.getPassword() == null) {
                usuario.setPassword(usuarioExistente.getPassword());
            } else if (usuario.getPassword() != null && !usuario.getPassword().isEmpty()) {
                usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
            }
        }
        
        if (usuario.getRol() != null && usuario.getRol().getId() != null) {
            rolRepository.findById(usuario.getRol().getId()).ifPresent(usuario::setRol);
        }

        return usuarioRepository.save(usuario);
    }
    
    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }
    
    public boolean existeEmail(String email) {
        return usuarioRepository.existsByEmail(email);
    }
    
    public boolean existeEmail(String email, Long excludeId) {
        Optional<Usuario> usuario = usuarioRepository.findByEmail(email);
        return usuario.isPresent() && !usuario.get().getId().equals(excludeId);
    }
    
    // Métodos para roles
    public List<Rol> listarRoles() {
        return rolRepository.findAll();
    }
    
    public Optional<Rol> obtenerRolPorId(Long id) {
        return rolRepository.findById(id);
    }
    
    // Métodos específicos del negocio
    public List<Usuario> buscarPorRol(String rolNombre) {
        return usuarioRepository.findByRolNombre(rolNombre);
    }
    
    public List<Usuario> buscarActivos() {
        return usuarioRepository.findByActivoTrue();
    }
    
    public long contarUsuariosActivos() {
        return usuarioRepository.findByActivoTrue().size();
    }
    
    public long contarUsuariosInactivos() {
        return usuarioRepository.findAll().size() - contarUsuariosActivos();
    }
}