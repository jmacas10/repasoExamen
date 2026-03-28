package Uisrael.jmacas.servicio;

import Uisrael.jmacas.entidades.Materia;

import java.util.List;

public interface IMateriaServicio {
    public void InsertarMateria(Materia nuevaMa);

	public void EditarMateria(Materia editarMa);

	public List<Materia> listarMa();
    public void eliminarMateria(int idMateria);
	public Materia buscarMateriaId(int idMateria);
}
