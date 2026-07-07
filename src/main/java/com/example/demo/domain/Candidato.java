package com.example.demo.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "candidatos")
public class Candidato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    private String vaga;

    // Construtor padrão (obrigatório para o JPA)
    public Candidato() {}

    // Construtor completo
    public Candidato(String nome, String vaga) {
        this.nome = nome;
        this.vaga = vaga;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getVaga() { return vaga; }
    public void setVaga(String vaga) { this.vaga = vaga; }
}