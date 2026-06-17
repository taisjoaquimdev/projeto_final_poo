package model;


public final class Registro {


    private final String dataHora;
    private final String descricao;

    public Registro(String dataHora, String descricao) {
        this.dataHora = dataHora;
        this.descricao = descricao;
    }


    public String getDataHora() {
        return dataHora;
    }

    public String getDescricao() {
        return descricao;
    }
}