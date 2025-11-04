package com.atividade.model;

import java.math.BigDecimal;

/**
 * Entidade que representa um Vendedor no sistema
 * 
 * @author Miguel Sanz
 * @version 1.0
 */
public class Vendedor {
    private int id;
    private String nome;
    private BigDecimal salario;
    
    public Vendedor() {}
    
    public Vendedor(int id, String nome, BigDecimal salario) {
        this.id = id;
        this.nome = nome;
        this.salario = salario;
    }
    
    // Getters
    public int getId() { 
        return id; 
    }
    
    public String getNome() { 
        return nome; 
    }
    
    public BigDecimal getSalario() { 
        return salario; 
    }
    
    // Setters com validações
    public void setId(int id) { 
        if (id < 0) {
            throw new IllegalArgumentException("ID não pode ser negativo");
        }
        this.id = id; 
    }
    
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        if (nome.length() > 100) {
            throw new IllegalArgumentException("Nome muito longo (máx. 100 caracteres)");
        }
        this.nome = nome.trim();
    }
    
    public void setSalario(BigDecimal salario) {
        if (salario == null) {
            throw new IllegalArgumentException("Salário não pode ser nulo");
        }
        if (salario.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Salário não pode ser negativo");
        }
        this.salario = salario;
    }
    
    @Override
    public String toString() {
        return String.format("Vendedor[id=%d, nome=%s, salario=%.2f]", 
                           id, nome, salario);
    }
}