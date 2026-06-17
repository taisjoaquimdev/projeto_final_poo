package model;

public class HabitoDiario extends Habito {

    public HabitoDiario(int id, String nome, CategoriaHabito categoria, Prioridade prioridade) {
        super(id, nome, categoria, prioridade);
    }

    @Override
    public void exibir() {
        System.out.println(
                "ID: " + getId() +
                        " | Nome: " + getNome() +
                        " | Categoria: " + getCategoria() +
                        " | Prioridade: " + getPrioridade() +
                        " | Status: " + (isConcluido() ? "Concluído" : "Pendente")
        );
    }
}