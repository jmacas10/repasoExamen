package Uisrael.jmacas.servicio;

import Uisrael.jmacas.entidades.Inscripcion;
import Uisrael.jmacas.entidades.Materia;

import java.util.List;

public interface IInscripcionServicio {

        public void InsertarInscripcion(Inscripcion nuevaInsc);

	public void EditarInscripcion(Inscripcion editarInsc);

	public List<Inscripcion> listarInsc();
    public void eliminarInscripcion(int idInscripcion);
	public Inscripcion buscarInscripcionId(int idInscripcion);
}
