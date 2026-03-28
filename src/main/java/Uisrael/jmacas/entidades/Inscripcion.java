package Uisrael.jmacas.entidades;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
@Entity
@Data
public class Inscripcion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idInscripcion;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date fInscripcion;

       	@ManyToOne
	@JoinColumn(name = "fkEstudiante")
	private Estudiante fkEstudiante;

              	@ManyToOne
	@JoinColumn(name = "fkMateria")
	private Materia fkMateria;
}

