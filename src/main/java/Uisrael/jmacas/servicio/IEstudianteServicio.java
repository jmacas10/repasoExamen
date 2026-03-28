package Uisrael.jmacas.servicio;

import Uisrael.jmacas.entidades.Estudiante;
import Uisrael.jmacas.entidades.Inscripcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IEstudianteServicio {

         public void InsertarEstudiante(Estudiante nuevoEstu);

	public void EditarEstudiante(Estudiante editarEstu);

	public List<Estudiante> listarEstu();
    public void eliminarEstudiante(int idEstudiante);
	public Estudiante buscarEstudianteId(int idEstudiante);
}
