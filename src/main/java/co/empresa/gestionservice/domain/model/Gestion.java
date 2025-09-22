package co.empresa.gestionservice.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "gestion", schema = "public")
public class Gestion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message ="No puede estar vacio")
    @Size(min=2, max=20, message="El tamaño tiene que estar entre 2 y 20")
    @Column(nullable=false)
    private String nombre;

    @Size(max = 255, message = "La descripción no puede tener más de 255 caracteres")
    private String descripcion;

    @Min(value = 0, message = "El precio no puede ser negativo")
    @NotNull(message = "El precio es obligatorio")
    @Column(nullable = false)
    private Double precio;

    @NotNull(message = "La orden no puede estar vacia")
    @Min(value = 0, message = "El pedido no puede ser negativo")
    private Integer orden;

    @Size(max = 100, message = "El nombre no puede exceder los 100 caracteres")
    @Pattern(
            regexp ="^[\\w,\\s-]+\\.(jpg|jpeg|png|gif|bmp|webp)$",
            message = "El nombre del archivo debe ser valido y tener una extension permitida"
    )
    private String foto;
}
//    private Long id;
//    private String nombre;
//    private String descripcion;
//    private String precio;