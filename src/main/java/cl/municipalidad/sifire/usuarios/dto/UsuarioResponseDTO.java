package cl.municipalidad.sifire.usuarios.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioResponseDTO {
    private Long idUsuario;
    private String nombre;
    private String email;
    private String telefono;
    private String tipoUsuario;
    private LocalDate fechaRegistro;
    private Integer activo;
}
