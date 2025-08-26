package com.brenddev.estoque_api.model;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity //@Entity → indica que esta classe é uma entidade JPA, ou seja, será mapeada para uma tabela no banco de dados (produto).
public class Produto {

    @Id //@Id → define a chave primária da tabela.
    @GeneratedValue(strategy = GenerationType.IDENTITY) //@GeneratedValue(strategy = GenerationType.IDENTITY) → o banco vai gerar o valor automaticamente (auto-increment).
    private Long id;

    private String nome;

    private BigDecimal preco;

    private int quantidade;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}



