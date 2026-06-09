package pe.edu.idat.app_web_security.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import pe.edu.idat.app_web_security.model.Rol;
import pe.edu.idat.app_web_security.model.Usuario;
import pe.edu.idat.app_web_security.repository.UsuarioRepository;

@RequiredArgsConstructor
@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private BCryptPasswordEncoder bCrypt = new BCryptPasswordEncoder();

    public Usuario getUserByUsername(String username){
        return usuarioRepository.findByNomusuario(username);
    }

    public Usuario saveUser(Usuario usuario){
        usuario.setPassword(bCrypt.encode(usuario.getPassword()));
        Rol rol = new Rol();
        rol.setIdrol(1);
        usuario.setRol(rol);
        usuario.setActivo(true);
        return usuarioRepository.save(usuario);
    }
}
