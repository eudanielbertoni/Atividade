// Dentro de br.com.seuprojeto.service.EventoService
package br.com.seuprojeto.service;

import br.com.seuprojeto.model.Evento;
import java.io.*; // Para ler e escrever arquivos
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class EventoService {
    private List<Evento> eventos = new ArrayList<>();
    private static final String NOME_ARQUIVO = "events.data";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public EventoService() {
        carregarEventosDoArquivo(); // Carrega os eventos ao iniciar
    }

    public void criarEvento(String nome, String endereco, String categoria, LocalDateTime horario, String descricao) {
        Evento novoEvento = new Evento(nome, endereco, categoria, horario, descricao);
        this.eventos.add(novoEvento);
        salvarEventosNoArquivo(); // Salva toda vez que um novo evento é criado
    }

    public List<Evento> getEventos() {
        // Ordena os eventos por data antes de retornar
        eventos.sort((e1, e2) -> e1.getHorario().compareTo(e2.getHorario()));
        return eventos;
    }

    private void salvarEventosNoArquivo() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(NOME_ARQUIVO))) {
            for (Evento evento : eventos) {
                // Formato simples: nome;endereco;categoria;horario;descricao
                String linha = String.join(";",
                        evento.getNome(),
                        evento.getEndereco(),
                        evento.getCategoria(),
                        evento.getHorario().format(FORMATTER),
                        evento.getDescricao()
                );
                writer.write(linha);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar eventos: " + e.getMessage());
        }
    }

    private void carregarEventosDoArquivo() {
        File arquivo = new File(NOME_ARQUIVO);
        if (!arquivo.exists()) {
            return; // Se o arquivo não existe, não há o que carregar
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(NOME_ARQUIVO))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length == 5) {
                    String nome = partes[0];
                    String endereco = partes[1];
                    String categoria = partes[2];
                    LocalDateTime horario = LocalDateTime.parse(partes[3], FORMATTER);
                    String descricao = partes[4];
                    this.eventos.add(new Evento(nome, endereco, categoria, horario, descricao));
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao carregar eventos: " + e.getMessage());
        }
    }
}