package com.senai.adoca.apilivros.controllers;

import com.senai.adoca.apilivros.models.Livro;
import com.senai.adoca.apilivros.services.LivroService; // Usando o Service
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/livros")
public class LivrosController {

    @Autowired
    private LivrosService service; // Injetando o Service

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("livros", service.listarTodos());
        return "index";
    }

    @GetMapping("/novo")
    public String novoLivro(Model model) {
        model.addAttribute("livro", new Livros());
        return "form";
    }
    
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Livros livro) {
        service.salvar(livro);
        return "redirect:/livros";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Livros livro = service.buscarPorId(id);
        model.addAttribute("livro", livro);
        return "form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        service.excluir(id);
        return "redirect:/livros";
    }
}
