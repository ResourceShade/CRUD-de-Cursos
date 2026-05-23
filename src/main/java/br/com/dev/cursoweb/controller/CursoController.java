package br.com.dev.cursoweb.controller;

import br.com.dev.cursoweb.service.CursoService;
import br.com.dev.cursoweb.dto.CursoRequestDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public String listarCursos(Model model) {
        model.addAttribute("cursos", cursoService.listarCursos());
        return "cursos/list";
    }

    @GetMapping("/novo")
    public String formNovoCurso(Model model) {
        model.addAttribute("curso", new CursoRequestDTO());
        return "cursos/form";
    }

    @PostMapping
    public String salvarCurso(@ModelAttribute CursoRequestDTO dto) {
        cursoService.criarCurso(dto);
        return "redirect:/cursos";
    }

    @GetMapping("/{id}")
    public String detalhesCurso(@PathVariable String id, Model model) {
        model.addAttribute("curso", cursoService.buscarPorId(id));
        return "cursos/details";
    }

    @PostMapping("/{id}/delete")
    public String deletar(@PathVariable String id) {
        cursoService.deletarCurso(id);
        return "redirect:/cursos";
    }

    @PostMapping("/{id}/active")
    public String alterarStatus(@PathVariable String id) {
        cursoService.alterarStatus(id);
        return "redirect:/cursos";
    }
}