package pe.edu.idat.app_web_security.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import pe.edu.idat.app_web_security.dto.UsuarioSecurity;
import pe.edu.idat.app_web_security.model.Rol;
import pe.edu.idat.app_web_security.model.Usuario;

import java.util.Collections;
import java.util.List;

@RequiredArgsConstructor
@Service
public class DetalleUsuarioService implements UserDetailsService {

    private final UsuarioService usuarioService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioService.getUserByUsername(username);
        return getUserSecurity(usuario,
                getRoleUser(usuario.getRol()));
    }

    private List<GrantedAuthority> getRoleUser(Rol rol){
        if(rol == null)
            return Collections.emptyList();
        return List.of(new SimpleGrantedAuthority(rol.getNomrol()));
    }

    private UsuarioSecurity getUserSecurity(Usuario usuario,
                                            List<GrantedAuthority> authorityList){
        UsuarioSecurity usuarioSecurity = new UsuarioSecurity(
                usuario.getNomusuario(),
                usuario.getPassword(),
                usuario.getActivo(),
                true, true, true,
                authorityList);
        usuarioSecurity.setEmail(usuario.getEmail());
        return usuarioSecurity;
    }
}
