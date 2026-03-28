package Uisrael.jmacas.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import org.hibernate.annotations.Comment;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Date;
@Entity
@Data
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idEstudiante;

    private String  nombre;
    private String  apellido;
    private String direccion;
	@Comment("Identificacion, cedula, ruc, pasaporte")
	@Column(name = "identificacion", length = 15, unique=true)
	private String identificacion;

	@Comment("Numero de celular")
	@Column(name = "celular", length = 20, unique=true)
	private String celular;

	@Comment("Correo electronico")
	@Column(name = "email", length = 150, unique=true)
	private String email;
	
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fnaciento;

}
