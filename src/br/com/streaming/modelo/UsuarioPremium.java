package br.com.streaming.modelo;

import java.util.ArrayList;
import java.util.List;

public class UsuarioPremium extends Usuario {
    private static final int LIMITE_DOWNLOADS = 500;
    private List<Musica> musicasBaixadas;
    private double mensalidade;

    public UsuarioPremium(String id, String nome, String email, double mensalidade) {
        super(id, nome, email);
        this.mensalidade = mensalidade;
        this.musicasBaixadas = new ArrayList<>();
    }

    @Override
    public String getTipoPlano() { return "PREMIUM"; }

    @Override
    public int getLimiteDownloads() { return LIMITE_DOWNLOADS; }

    @Override
    public boolean podeOuvirSemAnuncios() { return true; }

    public void baixarMusica(Musica musica) {
        if (musicasBaixadas.size() >= LIMITE_DOWNLOADS) {
            System.out.println("Limite de " + LIMITE_DOWNLOADS + " downloads atingido.");
            return;
        }
        if (musica.isBaixado()) {
            System.out.println("\"" + musica.getTitulo() + "\" ja esta baixada.");
            return;
        }
        musica.baixar();
        musicasBaixadas.add(musica);
    }

    public List<Musica> getMusicasBaixadas() { return musicasBaixadas; }
    public double getMensalidade() { return mensalidade; }

    @Override
    public void exibirPerfil() {
        super.exibirPerfil();
        System.out.printf("   Mensalidade: R$ %.2f%n", mensalidade);
        System.out.println("   Downloads realizados: " + musicasBaixadas.size() + "/" + LIMITE_DOWNLOADS);
        System.out.println("   Sem anuncios: sim");
    }
}
