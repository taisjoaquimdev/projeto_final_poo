package service;

import model.CategoriaHabito;
import model.HabitoDiario;
import model.Prioridade;
import repository.Repositorio;

import java.io.*;

public class ArquivoPersistencia implements Persistencia {

    private final Repositorio<HabitoDiario> repositorio;
    private final String NOME_ARQUIVO = "habitos.txt";


    public ArquivoPersistencia(Repositorio<HabitoDiario> repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public void salvar() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(NOME_ARQUIVO))) {
            for (HabitoDiario h : repositorio.listar()) {

                writer.write(h.getId() + ";" +
                        h.getNome() + ";" +
                        h.getCategoria().name() + ";" +
                        h.getPrioridade().name() + ";" +
                        h.isConcluido());
                writer.newLine();
            }
            System.out.println("\n[Dados salvos com sucesso em " + NOME_ARQUIVO + "]");
        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }

    @Override
    public void carregar() {
        File arquivo = new File(NOME_ARQUIVO);
        if (!arquivo.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] dados = linha.split(";");

                int id = Integer.parseInt(dados[0]);
                String nome = dados[1];
                CategoriaHabito categoria = CategoriaHabito.valueOf(dados[2]);
                Prioridade prioridade = Prioridade.valueOf(dados[3]);
                boolean concluido = Boolean.parseBoolean(dados[4]);


                HabitoDiario habito = new HabitoDiario(id, nome, categoria, prioridade);
                if (concluido) {
                    habito.concluir(); // Método que altera o estado para concluído
                }

                repositorio.adicionar(habito);
            }
            System.out.println("[Dados carregados com sucesso!]");
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Erro ao carregar o arquivo: " + e.getMessage());
        }
    }
}