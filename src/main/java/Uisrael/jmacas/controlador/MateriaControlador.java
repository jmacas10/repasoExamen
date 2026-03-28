package Uisrael.jmacas.controlador;

import Uisrael.jmacas.entidades.Curso;
import Uisrael.jmacas.entidades.Materia;
import Uisrael.jmacas.servicio.ICursoServicio;
import Uisrael.jmacas.servicio.IMateriaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class MateriaControlador {
    @Autowired
    private IMateriaServicio servicioMateria;
	@Autowired
 	ICursoServicio servicioCurso;

     // nuevo
	@GetMapping("/nuevamaterias") // url de llamada durl
	public String crearMateria(Model model) {
		model.addAttribute("nuevaMateria", new Materia());// envia el objeto al formulario
		model.addAttribute("cursos",servicioCurso.listarCurso());
		return "/paginas/materias";// ruta de la pagina
	}

	// listar
	@GetMapping("/listarmaterias")
	public String listarmateria(Model model) {
		List<Materia> listarMateria = servicioMateria.listarMa();
		model.addAttribute("lista", listarMateria);

		return "/paginas/listarmaterias";
	}
	// guardar
	@PostMapping("/insertarmaterias")
	public String guardarMateria(@ModelAttribute("nuevaMateria") Materia nuevamMateria) {
		//nuevoeEstudiante.setFechaCreacion(new Date());
		servicioMateria.InsertarMateria(nuevamMateria);
		return "redirect:/listarmaterias";
	}

	// editar idCliente
	@GetMapping("/editarmaterias/{idmateria}")
	public String editarMateria(@PathVariable(value = "idmateria") int idMateria, Model model) {
		Materia materiarecuperado = servicioMateria.buscarMateriaId(idMateria);
		model.addAttribute("nuevaMateria", materiarecuperado);
		model.addAttribute("cursos",servicioCurso.listarCurso());
		// return "/acmeModa/clientes";
		return "/paginas/materias";// ruta de la pagina
	}

	// eliminar
	@GetMapping("/eliminarmaterias/{idmateria}")
	public String eliminarMateria(@PathVariable(value = "idmateria") int idMateria, Model model) {
		servicioMateria.eliminarMateria(idMateria);
		return "redirect:/listarmaterias";
	}

}
