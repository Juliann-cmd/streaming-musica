package br.com.streaming.modelo;

import br.com.streaming.servico.Reproduzivel;
import br.com.streaming.servico.Baixavel;
import br.com.streaming.util.FormatadorTempo;

public class Musica extends ItemReproducao implements Reproduzivel, Baixavel {
    private String artista;
    private String album;
    private int anoLancamento;
    private boolean reproduzindo;
    private boolean baixado;
    private double tamanhoMB;

    public Musica(String id, String titulo, String artista, String album,
                  int anoLancamento, int duracaoSegundos, String genero, double tamanhoMB) {
        super(id, titulo, duracaoSegundos, genero);
        this.artista = artista;
        this.album = album;
        this.anoLancamento = anoLancamento;
        this.tamanhoMB = tamanhoMB;
        this.reproduzindo = false;
        this.baixado = false;
    }

    public String getArtista() { return artista; }
    public String getAlbum() { return album; }
    public int getAnoLancamento() { return anoLancamento; }

    @Override
    public void reproduzir() {
        reproduzindo = true;
        System.out.println("Reproduzindo: " + getTitulo() + " - " + artista
                + " (" + FormatadorTempo.formatar(getDuracaoSegundos()) + ")");
    }

    @Override
    public void pausar() {
        reproduzindo = false;
        System.out.println("Pausado: " + getTitulo());
    }

    @Override
    public void parar() {
        reproduzindo = false;
        System.out.println("Parado: " + getTitulo());
    }

    @Override
    public boolean isReproduzindo() { return reproduzindo; }

    @Override
    public void baixar() {
        baixado = true;
        System.out.println("Download concluido: " + getTitulo() + " (" + tamanhoMB + " MB)");
    }

    @Override
    public boolean isBaixado() { return baixado; }

    @Override
    public double getTamanhoMB() { return tamanhoMB; }

    @Override
    public String getDescricao() {
        return getTitulo() + " por " + artista + " | Album: " + album
                + " | " + anoLancamento + " | " + FormatadorTempo.formatar(getDuracaoSegundos());
    }

    @Override
    public String toString() {
        return super.toString() + " | " + artista + " | " + FormatadorTempo.formatar(getDuracaoSegundos());
    }
}
