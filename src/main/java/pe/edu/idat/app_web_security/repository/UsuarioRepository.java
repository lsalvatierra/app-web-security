package pe.edu.idat.app_web_security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.idat.app_web_security.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    //select * from usuario where nomusuario=?
    Usuario findByNomusuario(String nomusuario);

}
