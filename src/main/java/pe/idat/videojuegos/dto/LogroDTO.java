package pe.idat.videojuegos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class LogroDTO {

    private Long id;
    @NotBlank(message = "Este campo es obligatorio")
    @Size( min = 3, max =100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;
    @NotBlank(message = "Este campo es obligatorio")
    @Size( min = 5, max =500, message = "La descripción no puede exeder a los 500 caracteres")
    private String descripcion;
    @NotBlank(message = "Este campo es obligatorio")
    @Size( min = 1, max = 3, message = "El puntos debe tener entre 1 y 3 caracteres")
    private String puntos;
    @Size( min = 1, max = 100, message = "La categoria no puede excer a los 100 caracteres")
    private String categoria;
}
