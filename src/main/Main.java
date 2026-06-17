package main;

import model.CategoriaHabito;
import model.HabitoDiario;
import model.Prioridade;
import repository.Repositorio;
import service.ArquivoPersistencia;
import service.Persistencia;

import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Repositorio<HabitoDiario> repositorio = new Repositorio<>();


        Persistencia persistencia = new ArquivoPersistencia(repositorio);
        persistencia.carregar();


        int proximoId = 1;
        for (HabitoDiario h : repositorio.listar()) {
            if (h.getId() >= proximoId) {
                proximoId = h.getId() + 1;
            }
        }

        while (true) {
            System.out.println("\n DIÁRIO DE HÁBITOS ");
            System.out.println("1 - Cadastrar hábito");
            System.out.println("2 - Listar hábitos ");
            System.out.println("3 - Concluir hábito");
            System.out.println("4 - Salvar e Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome do hábito: ");
                    String nome = scanner.nextLine();

                    System.out.println("\nCategorias:");
                    for (CategoriaHabito categoria : CategoriaHabito.values()) {
                        System.out.println(categoria.ordinal() + " - " + categoria);
                    }
                    System.out.print("Escolha a categoria: ");
                    int catEscolhida = scanner.nextInt();

                    System.out.println("\nPrioridades:");
                    for (Prioridade prioridade : Prioridade.values()) {
                        System.out.println(prioridade.ordinal() + " - " + prioridade);
                    }
                    System.out.print("Escolha a prioridade: ");
                    int priEscolhida = scanner.nextInt();

                    HabitoDiario novoHabito = new HabitoDiario(
                            proximoId++,
                            nome,
                            CategoriaHabito.values()[catEscolhida],
                            Prioridade.values()[priEscolhida]
                    );

                    repositorio.adicionar(novoHabito);
                    System.out.println("\nHábito cadastrado com sucesso!");
                    break;

                case 2:
                    if (repositorio.listar().isEmpty()) {
                        System.out.println("\nNenhum hábito cadastrado.");
                    } else {

                        Collections.sort(repositorio.listar(), new Comparator<HabitoDiario>() {
                            @Override
                            public int compare(HabitoDiario h1, HabitoDiario h2) {
                                return h1.getNome().compareToIgnoreCase(h2.getNome());
                            }
                        });

                        System.out.println("\n LISTA DE HÁBITOS ");
                        for (HabitoDiario h : repositorio.listar()) {
                            h.exibir();
                        }
                    }
                    break;

                case 3:
                    if (repositorio.listar().isEmpty()) {
                        System.out.println("\nNenhum hábito para concluir.");
                    } else {
                        System.out.println("\n SELECIONE O ID PARA CONCLUIR ");
                        for (HabitoDiario h : repositorio.listar()) {
                            System.out.println("ID: " + h.getId() + " | Nome: " + h.getNome() + " [" + (h.isConcluido() ? "Concluído" : "Pendente") + "]");
                        }
                        System.out.print("Digite o ID do hábito: ");
                        int idConcluir = scanner.nextInt();

                        boolean encontrado = false;
                        for (HabitoDiario h : repositorio.listar()) {
                            if (h.getId() == idConcluir) {
                                h.concluir();
                                System.out.println("\n Hábito '" + h.getNome() + "' marcado como concluído!");
                                encontrado = true;
                                break;
                            }
                        }
                        if (!encontrado) {
                            System.out.println("\nHábito com ID informado não foi encontrado.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\nSalvando dados...");
                    persistencia.salvar();
                    System.out.println("Até mais!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}