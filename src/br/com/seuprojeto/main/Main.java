// Dentro de br.com.seuprojeto.main.Main
package br.com.seuprojeto.main;

import br.com.seuprojeto.model.Evento;
import br.com.seuprojeto.service.EventoService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EventoService eventoService = new EventoService();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        // Lógica do menu principal
        while (true) {
            System.out.println("\n--- Gerenciador de Eventos ---");
            System.out.println("1. Criar novo evento");
            System.out.println("2. Listar todos os eventos");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir a nova linha

            switch (opcao) {
                case 1:
                    try {
                        System.out.print("Nome do evento: ");
                        String nome = scanner.nextLine();
                        System.out.print("Endereço: ");
                        String endereco = scanner.nextLine();
                        System.out.print("Categoria (festas, shows, etc.): ");
                        String categoria = scanner.nextLine();
                        System.out.print("Horário (dd/MM/yyyy HH:mm): ");
                        String horarioStr = scanner.nextLine();
                        LocalDateTime horario = LocalDateTime.parse(horarioStr, formatter);
                        System.out.print("Descrição: ");
                        String descricao = scanner.nextLine();

                        eventoService.criarEvento(nome, endereco, categoria, horario, descricao);
                        System.out.println("Evento criado com sucesso!");

                    } catch (DateTimeParseException e) {
                        System.err.println("Formato de data e hora inválido. Use dd/MM/yyyy HH:mm.");
                    }
                    break;
                case 2:
                    System.out.println("\n--- Lista de Eventos ---");
                    for (Evento evento : eventoService.getEventos()) {
                        System.out.println("Nome: " + evento.getNome());
                        System.out.println("Data/Hora: " + evento.getHorario().format(formatter));
                        System.out.println("Local: " + evento.getEndereco());
                        System.out.println("--------------------");
                    }
                    break;
                case 3:
                    System.out.println("Saindo do sistema...");
                    scanner.close();
                    return; // ou System.exit(0);
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}