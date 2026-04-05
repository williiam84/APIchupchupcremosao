package com.apitalita.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
@Entity
@Table (name = "cupom")
public class Cupom {
    @Id
            @GeneratedValue (strategy = GenerationType.IDENTITY)
            long id;
    String nome;
    Integer desconto;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Integer getDesconto() { return desconto; }
    public void setDesconto(Integer desconto) { this.desconto = desconto; }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
}
