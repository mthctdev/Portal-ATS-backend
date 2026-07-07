package com.example.demo.controller;

import com.example.demo.domain.Candidato;
import com.example.demo.repository.CandidatoRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping; // <-- IMPORTANTE
import org.springframework.web.bind.annotation.RequestBody; // <-- IMPORTANTE
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/candidatos")
public class CandidatoController {

    private final CandidatoRepository candidatoRepository;

    public CandidatoController(CandidatoRepository candidatoRepository) {
        this.candidatoRepository = candidatoRepository;
        
        if (candidatoRepository.count() == 0) {
            candidatoRepository.save(new Candidato("Matheus Tobia", "Desenvolvedor Java"));
            candidatoRepository.save(new Candidato("Ana Silva", "Analista de Infraestrutura"));
        }
    }

    @GetMapping
    public List<Candidato> listarCandidatos() {
        return candidatoRepository.findAll();
    }

    // 🆕 NOVO MÉTODO: Recebe o JSON do Angular e salva no banco!
    @PostMapping
    public Candidato cadastrarCandidato(@RequestBody Candidato candidato) {
        return candidatoRepository.save(candidato);
    }
}