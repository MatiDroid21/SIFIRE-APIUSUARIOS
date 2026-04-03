package cl.municipalidad.sifire.usuarios.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "USUARIO")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "usuario_seq")
    @SequenceGenerator(
        name = "usuario_seq",
        sequenceName = "USUARIO_ID_USUARIO_SEQ",
        allocationSize = 1
    )
    @Column(name = "ID_USUARIO")
    private Long idUsuario;

    @Column(name = "NOMBRE", nullable = false, length = 100)
    private String nombre;

    @Column(name = "EMAIL", nullable = false, length = 150, unique = true)
    private String email;

    @Column(name = "TELEFONO", length = 20)
    private String telefono;

    @Column(name = "TIPO_USUARIO", nullable = false, length = 30)
    private String tipoUsuario;

    @Column(name = "PASSWORD_HASH", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "FECHA_REGISTRO", nullable = false)
    private LocalDate fechaRegistro;

    @Column(name = "ACTIVO", nullable = false)
    private Integer activo;

    // explicacion para mis compañeros, 
    /*
    el prepersist es un metodo que se ejecuta antes de que el objeto 
    sea persistido en la base de datos, esto sirve para asignar valores por defecto a los campos fechaRegistro y activo,
si el campo fechaRegistro es nulo, se asigna la fecha actual, y si el campo activo es nulo, se asigna el valor 1 (activo).
entonces no es necesario que el cliente envie estos campos al momento de crear un nuevo usuario, ya que se asignaran automaticamente.   
    */
    @PrePersist
    public void prePersist() {
        if (fechaRegistro == null) fechaRegistro = LocalDate.now();
        if (activo == null) activo = 1;
    }
}
