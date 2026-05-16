package br.com.streaming.modelo;

import br.com.streaming.servico.Reproduzivel;
import br.com.streaming.util.FormatadorTempo;
import java.util.ArrayList;
import java.util.List;

public class Playlist extends ItemReproducao implements Reproduzivel {
    private List<Musica> musicas;
    private String criador;
    private boolean reproduzindo;

    public Playlist(String id, String nome, String criador, String genero) {
        super(id, nome, 0, genero);
        this.criador = criador;
        this.musicas = new ArrayList<>();
        this.reproduzindo = false;
    }

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
        System.out.println("\"" + musica.getTitulo() + "\" adicionada a playlist \"" + getTitulo() + "\"");
    }

    public void removerMusica(Musica musica) {
        if (musicas.remove(musica)) {
            System.out.println("\"" + musica.getTitulo() + "\" removida da playlist \"" + getTitulo() + "\"");
        }
    }

    public List<Musica> getMusicas() { return musicas; }
    public String getCriador() { return criador; }
    public int getTotalMusicas() { return musicas.size(); }

    @Override
    public int getDuracaoSegundos() {
        return musicas.stream().mapToInt(Musica::getDuracaoSegundos).sum();
    }

    @Override
    public void reproduzir() {
        if (musicas.isEmpty()) {
            System.out.println("Playlist \"" + getTitulo() + "\" esta vazia.");
            return;
        }
        reproduzindo = true;
        System.out.println("Reproduzindo playlist: " + getTitulo()
                + " (" + musicas.size() + " musicas | " + FormatadorTempo.formatar(getDuracaoSegundos()) + ")");
        for (Musica m : musicas) {
            m.reproduzir();
        }
    }

    @Override
    public void pausar() {
        reproduzindo = false;
        System.out.println("Playlist pausada: " + getTitulo());
    }

    @Override
    public void parar() {
        reproduzindo = false;
        System.out.println("Playlist parada: " + getTitulo());
    }

    @Override
    public boolean isReproduzindo() { return reproduzindo; }

    public void listar() {
        System.out.println("\nPlaylist: " + getTitulo() + " | Criador: " + criador);
        System.out.println("   Total: " + musicas.size() + " musicas | Duracao: " + FormatadorTempo.formatar(getDuracaoSegundos()));
        if (musicas.isEmpty()) {
            System.out.println("   (vazia)");
        } else {
            for (int i = 0; i < musicas.size(); i++) {
                System.out.println("   " + (i + 1) + ". " + musicas.get(i));
            }
        }
    }

    @Override
    public String getDescricao() {
        return "Playlist: " + getTitulo() + " | " + musicas.size() + " musicas | Duracao: "
                + FormatadorTempo.formatar(getDuracaoSegundos());
    }
}
