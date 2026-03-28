package Uisrael.jmacas.servicio.servicio.impl;

import Uisrael.jmacas.entidades.Inscripcion;
import Uisrael.jmacas.repositorio.IInscripcionRepositorio;
import Uisrael.jmacas.servicio.IInscripcionServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class IInscripcionServicioImpl  implements IInscripcionServicio {
   @Autowired
    IInscripcionRepositorio repo;
    @Override
    public void InsertarInscripcion(Inscripcion nuevaInsc) {
 try {
        repo.save(nuevaInsc) ;
     }catch (Exception e) {

			System.out.println("Error al Insertar " + e.getMessage());
		}
    }

    @Override
    public void EditarInscripcion(Inscripcion editarInsc) {
try {
    repo.save(editarInsc);
}catch (Exception e){
    System.out.println("Error al Editar " + e.getMessage());
}
    }

    @Override
    public List<Inscripcion> listarInsc() {
      try {
    return repo.findAll();
}catch (Exception e){
    System.out.println("Error al listar " + e.getMessage());
}return null;
    }

    @Override
    public void eliminarInscripcion(int idInscripcion) {
try {
			repo.deleteById(idInscripcion);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Error al Eliminar " + e.getMessage());
		}
    }

    @Override
    public Inscripcion buscarInscripcionId(int idInscripcion) {
       try {
			return	repo.findById(idInscripcion).get();

		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Error al listar " + e.getMessage());
			return null;
		}
    }
}
