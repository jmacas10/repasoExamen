package Uisrael.jmacas.controlador;

import Uisrael.jmacas.entidades.Curso;
import Uisrael.jmacas.entidades.Estudiante;
import Uisrael.jmacas.servicio.ICursoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class CursoControlador {
@Autowired
    private ICursoServicio servicioCur;

   // nuevo
	@GetMapping("/nuevoscursos") // url de llamada durl
	public String crearCurso(Model model) {
		model.addAttribute("nuevoCurso", new Curso());// envia el objeto al formulario
		return "/paginas/cursos";// ruta de la pagina
	}

	// listar
	@GetMapping("/listarcursos")
	public String listarCurso(Model model) {
		List<Curso> listarCurso = servicioCur.listarCurso();
		model.addAttribute("lista", listarCurso);
		return "/paginas/listarcursos";
	}
	// guardar
	@PostMapping("/insertarcursos")
	public String guardarCurso(@ModelAttribute("nuevoCurso") Curso nuevoCurso) {
		//nuevoeEstudiante.setFechaCreacion(new Date());
		servicioCur.InsertarCurso(nuevoCurso);
		return "redirect:/listarcursos";
	}

	// editar idCliente
	@GetMapping("/editarcursos/{idcurso}")
	public String editarCurso(@PathVariable(value = "idcurso") int idCurso, Model model) {
		Curso cursorecuperado = servicioCur.buscarCursoId(idCurso);
		model.addAttribute("nuevoCurso", cursorecuperado);
		// return "/acmeModa/clientes";
		return "/paginas/cursos";// ruta de la pagina
	}

	// eliminar
	@GetMapping("/eliminarcursos/{idcurso}")
	public String eliminarCurso(@PathVariable(value = "idcurso") int idCurso, Model model) {
		servicioCur.eliminarCurso(idCurso);
		return "redirect:/listarcursos";
	}

}
