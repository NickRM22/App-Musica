package br.com.alura.minhasmusicas.modelos;

public class Audio {
    private String titulo;
    private int duracao, totalReproducao, curtidas;
    private int classificacao;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracao() {
        return duracao;
    }

    public int getTotalReproducao() {
        return totalReproducao;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public int getClassificacao() {
        return classificacao;
    }
    public void curtir() {
        this.curtidas++;

    }

    public void reproduzir() {
        this.totalReproducao++;

    }
}
