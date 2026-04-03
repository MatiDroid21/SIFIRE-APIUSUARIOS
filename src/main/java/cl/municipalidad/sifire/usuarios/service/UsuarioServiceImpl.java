package cl.municipalidad.sifire.usuarios.service;

import cl.municipalidad.sifire.usuarios.dto.UsuarioRequestDTO;
import cl.municipalidad.sifire.usuarios.dto.UsuarioResponseDTO;
import cl.municipalidad.sifire.usuarios.model.Usuario;
import cl.municipalidad.sifire.usuarios.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    // Convierte entidad → DTO de respuesta
    private UsuarioResponseDTO toResponseDTO(Usuario u) {
        return UsuarioResponseDTO.builder()
                .idUsuario(u.getIdUsuario())
                .nombre(u.getNombre())
                .email(u.getEmail())
                .telefono(u.getTelefono())
                .tipoUsuario(u.getTipoUsuario())
                .fechaRegistro(u.getFechaRegistro())
                .activo(u.getActivo())
                .build();
    }

    @Override
    public UsuarioResponseDTO crear(UsuarioRequestDTO request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Ya existe un usuario con el email: " + request.getEmail());
        }

        Usuario usuario = Usuario.builder()
                .nombre(request.getNombre())
                .email(request.getEmail())
                .telefono(request.getTelefono())
                .tipoUsuario(request.getTipoUsuario())
                .passwordHash(passwordEncoder.encode(request.getPassword())) // ← cambiar esto
                .build();

        return toResponseDTO(usuarioRepository.save(usuario));
    }

    @Override
    public Optional<UsuarioResponseDTO> buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .map(this::toResponseDTO);
    }

    @Override
    public Optional<UsuarioResponseDTO> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .map(this::toResponseDTO);
    }

    @Override
    public List<UsuarioResponseDTO> listarTodos() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<UsuarioResponseDTO> listarPorTipo(String tipoUsuario) {
        return usuarioRepository.findByTipoUsuario(tipoUsuario)
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<UsuarioResponseDTO> listarActivos() {
        return usuarioRepository.findByActivo(1)
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UsuarioResponseDTO actualizar(Long id, UsuarioRequestDTO request) {
        Usuario existente = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
        existente.setNombre(request.getNombre());
        existente.setEmail(request.getEmail());
        existente.setTelefono(request.getTelefono());
        existente.setTipoUsuario(request.getTipoUsuario());

        return toResponseDTO(usuarioRepository.save(existente));
    }

    @Override
    public void desactivar(Long id) {
        Usuario existente = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
        existente.setActivo(0);
        usuarioRepository.save(existente);
    }

    @Override
    public UsuarioResponseDTO login(String email, String password) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (usuario.getActivo() == 0) {
            throw new RuntimeException("Usuario inactivo");
        }

        if (!passwordEncoder.matches(password, usuario.getPasswordHash())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        return toResponseDTO(usuario);
    }
}