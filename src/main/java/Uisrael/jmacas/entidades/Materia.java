package Uisrael.jmacas.entidades;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Materia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idMateria;
    private String nombre;
    private String descripcion;


    	@ManyToOne
	@JoinColumn(name = "fkCurso")
	private Curso fkCurso;
}
