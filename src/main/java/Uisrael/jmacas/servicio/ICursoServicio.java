package Uisrael.jmacas.servicio;

import Uisrael.jmacas.entidades.Curso;



import java.util.List;

public interface ICursoServicio {
         public void InsertarCurso(Curso nuevoCurso);

	public void EditarCurso(Curso editarCurso);

	public List<Curso> listarCurso();
    public void eliminarCurso(int idCurso);
	public Curso buscarCursoId(int idCurso);
}
