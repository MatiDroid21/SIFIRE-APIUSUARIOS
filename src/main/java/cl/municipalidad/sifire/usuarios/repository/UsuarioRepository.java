package cl.municipalidad.sifire.usuarios.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.municipalidad.sifire.usuarios.model.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // metodos personalizados
    Optional<Usuario> findByEmail(String email);
    List<Usuario> findByTipoUsuario(String tipoUsuario);
    List<Usuario> findByActivo(Integer activo);
    boolean existsByEmail(String email);
}
