// Dentro de br.com.seuprojeto.model.Evento
package br.com.seuprojeto.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Evento {
    private String nome;
    private String endereco;
    private String categoria;
    private LocalDateTime horario; // Usar LocalDateTime é ideal para datas e horas
    private String descricao;
    private List<Usuario> participantes;

    // Construtor
    public Evento(String nome, String endereco, String categoria, LocalDateTime horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
        this.participantes = new ArrayList<>(); // Inicia a lista de participantes vazia
    }

    // Método para adicionar um participante
    public void adicionarParticipante(Usuario usuario) {
        this.participantes.add(usuario);
    }

    // Método para remover um participante
    public void removerParticipante(Usuario usuario) {
        this.participantes.remove(usuario);
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getCategoria() {
        return categoria;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public String getDescricao() {
        return descricao;
    }

    public List<Usuario> getParticipantes() {
        return participantes;
    }
// Getters e Setters (gere com Alt+Insert)
    // ...
}