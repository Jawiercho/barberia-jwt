package mx.com.barberia.service;

import mx.com.barberia.model.Usuario;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    
    private List<Usuario> usuarios = new ArrayList<>();
    
    public CustomUserDetailsService() {
        // Contraseña: password123 encriptada con BCrypt
        String encodedPassword = "$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG";
        
        // Usuario BARBERO
        usuarios.add(new Usuario("juan", encodedPassword, "juan@barberia.com", "BARBERO"));
        
        // Usuario CLIENTE
        usuarios.add(new Usuario("carlos", encodedPassword, "carlos@gmail.com", "CLIENTE"));
    }
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarios.stream()
            .filter(u -> u.getUsername().equals(username))
            .findFirst()
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
        
        return usuario;
    }
}