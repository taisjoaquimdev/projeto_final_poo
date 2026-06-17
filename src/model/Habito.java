package model;

public abstract class Habito {
    private int id;
    private String nome;
    private CategoriaHabito categoria;
    private Prioridade prioridade;
    protected boolean concluido;

    public Habito(int id, String nome, CategoriaHabito categoria, Prioridade prioridade) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.prioridade = prioridade;
        this.concluido = false;
    }

    public abstract void exibir();


    public int getId() { return this.id; }
    public String getNome() { return this.nome; }
    public CategoriaHabito getCategoria() { return this.categoria; }
    public Prioridade getPrioridade() { return this.prioridade; }
    public boolean isConcluido() { return this.concluido; }

    public void concluir() { this.concluido = true; }
}