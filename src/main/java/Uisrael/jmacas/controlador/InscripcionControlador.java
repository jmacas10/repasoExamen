package Uisrael.jmacas.controlador;

import Uisrael.jmacas.entidades.Inscripcion;
import Uisrael.jmacas.entidades.Materia;
import Uisrael.jmacas.servicio.IEstudianteServicio;
import Uisrael.jmacas.servicio.IInscripcionServicio;
import Uisrael.jmacas.servicio.IMateriaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class InscripcionControlador {
    @Autowired
    private IInscripcionServicio servicioInscripcion;
	@Autowired
	private IEstudianteServicio servicioEstudiante;
	@Autowired
	private IMateriaServicio servicioMateria;

     // nuevo
	@GetMapping("/nuevainscripcion") // url de llamada durl
	public String crearInscripcion(Model model) {
		model.addAttribute("nuevaInscripcion", new Inscripcion());// envia el objeto al formulario
				model.addAttribute("estudiantes",servicioEstudiante.listarEstu());//estudiante
				model.addAttribute("materias",servicioMateria.listarMa());//materias
		return "/paginas/inscripcion";// ruta de la pagina
	}

	// listar
	@GetMapping("/listarinscripcion")
	public String listarInscripcion(Model model) {
		List<Inscripcion> listarInscripcion = servicioInscripcion.listarInsc();
		model.addAttribute("lista", listarInscripcion);
		return "/paginas/listarinscripcion";
	}
	// guardar
	@PostMapping("/insertarinscripcion")
	public String guardarInscripcion(@ModelAttribute("nuevaInscripcion") Inscripcion nuevainscripcion, BindingResult result,
    RedirectAttributes redirectAttributes) {
		//nuevoeEstudiante.setFechaCreacion(new Date());
		servicioInscripcion.InsertarInscripcion(nuevainscripcion);
		return "redirect:/listarinscripcion";
	}

	// editar idCliente
	@GetMapping("/editarinscripcion/{idinscripcion}")
	public String editarInscripcion(@PathVariable(value = "idinscripcion") int idInscripcion, Model model) {
		Inscripcion inscripcionrecuperado = servicioInscripcion.buscarInscripcionId(idInscripcion);
		model.addAttribute("nuevaInscripcion", inscripcionrecuperado);
		model.addAttribute("estudiantes",servicioEstudiante.listarEstu());//estudiante
				model.addAttribute("materias",servicioMateria.listarMa());//materias
		// return "/acmeModa/clientes";
		return "/paginas/inscripcion";// ruta de la pagina
	}

	// eliminar
	@GetMapping("/eliminarinscripcion/{idinscripcion}")
	public String eliminarInscripcion(@PathVariable(value = "idinscripcion") int idInscripcion, Model model) {
		servicioInscripcion.eliminarInscripcion(idInscripcion);
		return "redirect:/listarinscripcion";
	}

}
