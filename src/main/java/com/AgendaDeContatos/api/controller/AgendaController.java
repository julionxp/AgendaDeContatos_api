package com.AgendaDeContatos.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.AgendaDeContatos.api.model.Agenda;
import com.AgendaDeContatos.api.repository.AgendaRepository;

@Controller
public class AgendaController {

    @Autowired
    private AgendaRepository agendaRepository;



    @GetMapping("/lista")
    public String mostrarPaginaLista(Model model) {
        model.addAttribute("agenda", new Agenda());
        model.addAttribute("agendas", agendaRepository.findAll());
        return "lista";
    }

    @GetMapping("/form")
    public String mostrarPaginaForm(Model model) {
        model.addAttribute("agenda", new Agenda());
        return "form";
    }

    @PostMapping("/form")
    public String novoContato(@ModelAttribute Agenda agenda) {
        agendaRepository.save(agenda);
        return "redirect:/lista";
    }

    @GetMapping("/deletar/{id}")
    public String deleteContato(@PathVariable Long id) {
        Agenda agenda = agendaRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        
        agendaRepository.delete(agenda);
        return "redirect:/lista";
    }

    @GetMapping("/editar/{id}")
    public String editarTarefa(@PathVariable Long id, Model model) {
        Agenda agenda = agendaRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));

        model.addAttribute("agenda", agenda);
        return "form";
    }

    @PostMapping("/editar")
    public String atualizarAgenda(@ModelAttribute Agenda agendaAtualizada) {
        Agenda agendaExistente = agendaRepository.findById(agendaAtualizada.getId())
            .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + agendaAtualizada.getId()));

        agendaExistente.setNome(agendaAtualizada.getNome());
        agendaExistente.setTelefone(agendaAtualizada.getTelefone());
        agendaExistente.setEmail(agendaAtualizada.getEmail());

        agendaRepository.save(agendaExistente);
        return "redirect:/lista";
    }

    @GetMapping("/buscar")
    public String buscarContato(@RequestParam String nome, Model model) {
        List<Agenda> agendas = agendaRepository.findByNomeContainingIgnoreCase(nome);

        model.addAttribute("agendas", agendas);
        model.addAttribute("termoBuscado", nome);

        return "lista";
}



}
