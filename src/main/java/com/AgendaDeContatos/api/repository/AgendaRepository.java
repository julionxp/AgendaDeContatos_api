package com.AgendaDeContatos.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.AgendaDeContatos.api.model.Agenda;

public interface AgendaRepository extends JpaRepository<Agenda, Long> {

    Optional<Agenda> findAllByNome(String nome);

    List<Agenda> findByNomeContainingIgnoreCase(String nome);
    
}
