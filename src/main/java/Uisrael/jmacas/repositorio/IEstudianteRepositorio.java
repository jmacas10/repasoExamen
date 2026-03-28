package Uisrael.jmacas.repositorio;

import Uisrael.jmacas.entidades.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEstudianteRepositorio extends JpaRepository<Estudiante, Integer> {
}
