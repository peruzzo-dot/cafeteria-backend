package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeItem;
    private Double preco;

    // Construtor vazio (obrigatório para o banco de dados)
    public Pedido() {}

    // Getters e Setters (para o Java conseguir ler e escrever os dados)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeItem() { return nomeItem; }
    public void setNomeItem(String nomeItem) { this.nomeItem = nomeItem; }

    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }
}

