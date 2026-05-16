package br.com.streaming.principal;

import br.com.streaming.modelo.*;
import br.com.streaming.servico.GeradorRecomendacoes;
import java.util.ArrayList;
import java.util.List;

public class StreamingMusica {

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("     SISTEMA DE STREAMING DE MUSICA");
        System.out.println("===========================================\n");

        // Catalogo
        List<Musica> catalogo = new ArrayList<>();
        Musica m1 = new Musica("M001", "Blinding Lights",      "The Weeknd",  "After Hours",          2019, 200, "Pop",     4.5);
        Musica m2 = new Musica("M002", "Bohemian Rhapsody",    "Queen",       "A Night at the Opera", 1975, 354, "Rock",    7.2);
        Musica m3 = new Musica("M003", "Gods Plan",            "Drake",       "Scorpion",             2018, 198, "Hip-Hop", 4.1);
        Musica m4 = new Musica("M004", "Shape of You",         "Ed Sheeran",  "Divide",               2017, 234, "Pop",     5.0);
        Musica m5 = new Musica("M005", "Rockstar",             "Post Malone", "Beerbongs",            2017, 218, "Hip-Hop", 4.8);
        Musica m6 = new Musica("M006", "Nothing Else Matters", "Metallica",   "Black Album",          1991, 389, "Rock",    8.1);
        catalogo.add(m1); catalogo.add(m2); catalogo.add(m3);
        catalogo.add(m4); catalogo.add(m5); catalogo.add(m6);
        System.out.println("Catalogo carregado com " + catalogo.size() + " musicas.\n");

        // Usuarios
        UsuarioFree    joao  = new UsuarioFree("U001", "Joao Silva",   "joao@email.com");
        UsuarioPremium maria = new UsuarioPremium("U002", "Maria Souza", "maria@email.com", 24.90);

        // --- Joao (FREE) ---
        separador("USUARIO FREE - Joao");
        joao.exibirPerfil();

        System.out.println("\n>>> Joao ouve musicas (com anuncios):");
        joao.exibirAnuncio();
        m1.reproduzir();
        joao.registrarHistorico(m1);
        joao.exibirAnuncio();
        m3.reproduzir();
        joao.registrarHistorico(m3);

        System.out.println("\n>>> Joao tenta fazer download:");
        if (joao.getLimiteDownloads() == 0) {
            System.out.println("Download nao disponivel no plano Free. Assine o Premium!");
        }

        System.out.println("\n>>> Joao cria uma playlist:");
        Playlist plFree = new Playlist("PL001", "Favoritos do Joao", joao.getNome(), "Variado");
        plFree.adicionarMusica(m1);
        plFree.adicionarMusica(m3);
        plFree.adicionarMusica(m4);
        joao.criarPlaylist(plFree);
        plFree.listar();

        System.out.println("\n>>> Recomendacoes para Joao:");
        GeradorRecomendacoes.exibirRecomendacoes(joao, catalogo);

        // --- Maria (PREMIUM) ---
        separador("USUARIO PREMIUM - Maria");
        maria.exibirPerfil();

        System.out.println("\n>>> Maria ouve musicas sem anuncios:");
        m2.reproduzir();
        maria.registrarHistorico(m2);
        m6.reproduzir();
        maria.registrarHistorico(m6);

        System.out.println("\n>>> Maria faz downloads offline:");
        maria.baixarMusica(m2);
        maria.baixarMusica(m6);
        maria.baixarMusica(m2); // ja baixada

        System.out.println("\n>>> Maria cria playlist e reproduz:");
        Playlist plPremium = new Playlist("PL002", "Rock Classico", maria.getNome(), "Rock");
        plPremium.adicionarMusica(m2);
        plPremium.adicionarMusica(m6);
        maria.criarPlaylist(plPremium);
        plPremium.listar();
        plPremium.reproduzir();

        System.out.println("\n>>> Recomendacoes para Maria:");
        GeradorRecomendacoes.exibirRecomendacoes(maria, catalogo);

        // --- Controles ---
        separador("CONTROLES DE REPRODUCAO");
        m4.reproduzir();
        System.out.println("Reproduzindo? " + m4.isReproduzindo());
        m4.pausar();
        System.out.println("Reproduzindo? " + m4.isReproduzindo());
        m4.parar();

        // --- Resumo ---
        separador("RESUMO FINAL");
        joao.exibirPerfil();
        maria.exibirPerfil();

        System.out.println("\n===========================================");
        System.out.println("      Sistema encerrado com sucesso!");
        System.out.println("===========================================");
    }

    private static void separador(String titulo) {
        System.out.println("\n===========================================");
        System.out.println("  " + titulo);
        System.out.println("===========================================");
    }
}
