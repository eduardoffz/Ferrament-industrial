package com.senai.ferramental.controller;

import com.senai.ferramental.model.Ferramenta;
import com.senai.ferramental.repository.FerramentaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Exercicio 6: Controlador de Rotas (Controller)
 * 
 * Gerencia os verbos HTTP para o sistema de ferramental industrial
 * utilizando o padrao PRG (Post-Redirect-Get) para evitar
 * duplicacoes de requisicoes.
 */
@Controller
public class FerramentaController {

    private final FerramentaRepository repository;

    public FerramentaController(FerramentaRepository repository) {
        this.repository = repository;
    }

    /**
     * GET /ferramentas
     * Lista todas as ferramentas e retorna a pagina HTML principal.
     * Insere a lista no Model sob a etiqueta "listaFerramentas"
     * e um objeto vazio "ferramenta" para o formulario de cadastro.
     */
    @GetMapping("/ferramentas")
    public String listar(Model model) {
        model.addAttribute("listaFerramentas", repository.listarTodas());
        model.addAttribute("ferramenta", new Ferramenta());
        return "lista";
    }

    /**
     * POST /ferramentas/salvar
     * Recebe o objeto Ferramenta enviado pelo formulario (Two-Way Binding)
     * e chama o metodo de persistencia manual.
     * Padrao PRG: redireciona para a listagem apos salvar.
     */
    @PostMapping("/ferramentas/salvar")
    public String salvar(@ModelAttribute Ferramenta ferramenta) {
        if (ferramenta.getId() != null && ferramenta.getId() > 0) {
            repository.update(ferramenta);
        } else {
            repository.salvar(ferramenta);
        }
        return "redirect:/ferramentas";
    }

    /**
     * GET /ferramentas/excluir/{id}  (Exercicio 10)
     * Remove a ferramenta pelo ID e redireciona para a listagem.
     * Padrao PRG: evita reenvio acidental via refresh do navegador.
     */
    @GetMapping("/ferramentas/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/ferramentas";
    }

    /**
     * GET /ferramentas/editar/{id}
     * Carrega a ferramenta para edicao no formulario.
     */
    @GetMapping("/ferramentas/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Ferramenta ferramenta = repository.buscarPorId(id);
        model.addAttribute("ferramenta", ferramenta);
        model.addAttribute("listaFerramentas", repository.listarTodas());
        return "lista";
    }
}
