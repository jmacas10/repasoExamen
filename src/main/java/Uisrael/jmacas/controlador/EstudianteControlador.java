package Uisrael.jmacas.controlador;

import Uisrael.jmacas.entidades.Estudiante;
import Uisrael.jmacas.servicio.IEstudianteServicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Date;
import java.util.List;

@Controller
public class EstudianteControlador {

   @Autowired
    public IEstudianteServicio servicioEstu;


   // nuevo
	@GetMapping("/nuevosestudiantes") // url de llamada durl
	public String crearEstudiante(Model model) {
		model.addAttribute("nuevoEstudiante", new Estudiante());// envia el objeto al formulario
		return "/paginas/estudiantes";// ruta de la pagina
	}

	// listar
	@GetMapping("/listarestudiantes")
	public String listarEstudiante(Model model) {
		List<Estudiante> listarEstudiante = servicioEstu.listarEstu();
		model.addAttribute("lista", listarEstudiante);
		return "/paginas/listarestudiantes";
	}
	// guardar
	@PostMapping("/insertarestudiante")
	public String guardarEstudiante(@ModelAttribute("nuevoEstudiante") Estudiante nuevoeEstudiante) {
		//nuevoeEstudiante.setFechaCreacion(new Date());
		servicioEstu.InsertarEstudiante(nuevoeEstudiante);
		return "redirect:/listarestudiantes";
	}

	// editar idCliente
	@GetMapping("/editarestudiante/{idestudiante}")
	public String editarEstudiante(@PathVariable(value = "idestudiante") int idEstudiante, Model model) {
		Estudiante esturecuperado = servicioEstu.buscarEstudianteId(idEstudiante);
		model.addAttribute("nuevoEstudiante", esturecuperado);
		// return "/acmeModa/clientes";
		return "/paginas/estudiantes";// ruta de la pagina
	}

	// eliminar
	@GetMapping("/eliminarestudiante/{idestudiante}")
	public String eliminarEstudiante(@PathVariable(value = "idestudiante") int idEstudiante, Model model) {
		servicioEstu.eliminarEstudiante(idEstudiante);
		return "redirect:/listarestudiantes";
	}
}
