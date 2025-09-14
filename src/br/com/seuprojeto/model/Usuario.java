// Dentro de br.com.seuprojeto.model.Usuario
package br.com.seuprojeto.model;

public class Usuario {
    private String nome;
    private String email;

    // Construtor
    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    // Getters e Setters (pode gerar no IntelliJ com Alt+Insert)
    public String getNome() {
        return nome;
    }

    // ... outros getters e setters
}