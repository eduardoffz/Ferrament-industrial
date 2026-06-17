package com.senai.ferramental.controller;

import com.senai.ferramental.model.Ferramenta;
import com.senai.ferramental.repository.FerramentaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FerramentaController {

    private final FerramentaRepository repository;

    public FerramentaController(FerramentaRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/ferramentas")
    public String listar(Model model) {
        model.addAttribute("listaFerramentas", repository.listarTodas());
        model.addAttribute("ferramenta", new Ferramenta());
        return "lista";
    }

    @PostMapping("/ferramentas/salvar")
    public String salvar(@ModelAttribute Ferramenta ferramenta) {
        if (ferramenta.getId() != null && ferramenta.getId() > 0) {
            repository.update(ferramenta);
        } else {
            repository.salvar(ferramenta);
        }
        return "redirect:/ferramentas";
    }

    @GetMapping("/ferramentas/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/ferramentas";
    }

    @GetMapping("/ferramentas/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Ferramenta ferramenta = repository.buscarPorId(id);
        model.addAttribute("ferramenta", ferramenta);
        model.addAttribute("listaFerramentas", repository.listarTodas());
        return "lista";
    }
}
