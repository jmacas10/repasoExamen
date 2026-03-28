package Uisrael.jmacas.servicio.servicio.impl;

import Uisrael.jmacas.entidades.Estudiante;
import Uisrael.jmacas.repositorio.IEstudianteRepositorio;
import Uisrael.jmacas.servicio.IEstudianteServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class IEstudianteServicioImpl implements IEstudianteServicio {
   @Autowired
    IEstudianteRepositorio repo;
    @Override
    public void InsertarEstudiante(Estudiante nuevoEstu) {
try {
        repo.save(nuevoEstu);
     }catch (Exception e) {

			System.out.println("Error al Insertar " + e.getMessage());
		}
    }

    @Override
    public void EditarEstudiante(Estudiante editarEstu) {
try {
    repo.save(editarEstu);
}catch (Exception e){
    System.out.println("Error al Editar " + e.getMessage());
}
    }

    @Override
    public List<Estudiante> listarEstu() {
        try {
    return repo.findAll();
}catch (Exception e){
    System.out.println("Error al listar " + e.getMessage());
}return null;
    }

    @Override
    public void eliminarEstudiante(int idEstudiante) {
try {
			repo.deleteById(idEstudiante);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Error al Eliminar " + e.getMessage());
		}
    }

    @Override
    public Estudiante buscarEstudianteId(int idEstudiante) {
       try {
			return	repo.findById(idEstudiante).get();

		} catch (Exception e) {

			System.out.println("Error al listar " + e.getMessage());
			return null;
		}
    }
}
