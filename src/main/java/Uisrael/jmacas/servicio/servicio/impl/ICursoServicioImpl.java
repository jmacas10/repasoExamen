package Uisrael.jmacas.servicio.servicio.impl;

import Uisrael.jmacas.entidades.Curso;
import Uisrael.jmacas.repositorio.ICursoRepositorio;
import Uisrael.jmacas.servicio.ICursoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ICursoServicioImpl implements ICursoServicio {
    @Autowired
    ICursoRepositorio repo;
    @Override
    public void InsertarCurso(Curso nuevoCurso) {
try {
        repo.save(nuevoCurso);
     }catch (Exception e) {

			System.out.println("Error al Insertar " + e.getMessage());
		}
    }

    @Override
    public void EditarCurso(Curso editarCurso) {
try {
    repo.save(editarCurso);
}catch (Exception e){
    System.out.println("Error al Editar " + e.getMessage());
}
    }

    @Override
    public List<Curso> listarCurso() {
         try {
    return repo.findAll();
}catch (Exception e){
    System.out.println("Error al listar " + e.getMessage());
}return null;
    }

    @Override
    public void eliminarCurso(int idCurso) {
try {
			repo.deleteById(idCurso);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Error al Eliminar " + e.getMessage());
		}
    }

    @Override
    public Curso buscarCursoId(int idCurso) {
        try {
			return	repo.findById(idCurso).get();

		} catch (Exception e) {

			System.out.println("Error al listar " + e.getMessage());
			return null;
		}
    }
}
