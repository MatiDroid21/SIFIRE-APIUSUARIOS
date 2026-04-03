package cl.municipalidad.sifire.usuarios.service;

import java.util.List;
import java.util.Optional;

import cl.municipalidad.sifire.usuarios.dto.UsuarioRequestDTO;
import cl.municipalidad.sifire.usuarios.dto.UsuarioResponseDTO;
import cl.municipalidad.sifire.usuarios.model.Usuario;

public interface UsuarioService {
    UsuarioResponseDTO crear(UsuarioRequestDTO request);
    Optional<UsuarioResponseDTO> buscarPorId(Long id);
    Optional<UsuarioResponseDTO> buscarPorEmail(String email);
    List<UsuarioResponseDTO> listarTodos();
    List<UsuarioResponseDTO> listarPorTipo(String tipoUsuario);
    List<UsuarioResponseDTO> listarActivos();
    UsuarioResponseDTO actualizar(Long id, UsuarioRequestDTO request);
    UsuarioResponseDTO login(String email, String password);
    void desactivar(Long id);
}