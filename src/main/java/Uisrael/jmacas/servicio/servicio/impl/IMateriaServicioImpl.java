package Uisrael.jmacas.servicio.servicio.impl;

import Uisrael.jmacas.entidades.Materia;
import Uisrael.jmacas.repositorio.IMateriaRepositorio;
import Uisrael.jmacas.servicio.IMateriaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class IMateriaServicioImpl implements IMateriaServicio {
    @Autowired
    IMateriaRepositorio repoMa;
    @Override
    public void InsertarMateria(Materia nuevaMa) {
     try {
        repoMa.save(nuevaMa) ;
     }catch (Exception e) {

			System.out.println("Error al Insertar " + e.getMessage());
		}
    }

    @Override
    public void EditarMateria(Materia editarMa) {
try {
    repoMa.save(editarMa);
}catch (Exception e){
    System.out.println("Error al Editar " + e.getMessage());
}

    }

    @Override
    public List<Materia> listarMa() {
      try {
    return repoMa.findAll();
}catch (Exception e){
    System.out.println("Error al listar " + e.getMessage());
}return null;
    }

    @Override
    public void eliminarMateria(int idMateria) {
	try {
			repoMa.deleteById(idMateria);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Error al Eliminar " + e.getMessage());
		}
    }

    @Override
    public Materia buscarMateriaId(int idMateria) {
      	try {
			return	repoMa.findById(idMateria).get();

		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Error al listar " + e.getMessage());
			return null;
		}
    }
}
