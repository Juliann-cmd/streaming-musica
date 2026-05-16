package br.com.streaming.modelo;

public abstract class ItemReproducao {
    private String id;
    private String titulo;
    private int duracaoSegundos;
    private String genero;

    public ItemReproducao(String id, String titulo, int duracaoSegundos, String genero) {
        this.id = id;
        this.titulo = titulo;
        this.duracaoSegundos = duracaoSegundos;
        this.genero = genero;
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public int getDuracaoSegundos() { return duracaoSegundos; }
    public String getGenero() { return genero; }

    public abstract String getDescricao();

    @Override
    public String toString() {
        return "[" + getId() + "] " + getTitulo() + " | " + getGenero();
    }
}
