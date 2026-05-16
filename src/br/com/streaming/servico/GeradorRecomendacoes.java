package br.com.streaming.servico;

import br.com.streaming.modelo.Musica;
import br.com.streaming.modelo.Usuario;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GeradorRecomendacoes {

    public static List<Musica> recomendar(Usuario usuario, List<Musica> catalogo) {
        List<String> generosOuvidos = usuario.getHistorico()
                .stream()
                .map(Musica::getGenero)
                .distinct()
                .collect(Collectors.toList());

        if (generosOuvidos.isEmpty()) {
            System.out.println("Sem historico para recomendar. Exibindo destaques gerais.");
            return catalogo.size() > 3 ? catalogo.subList(0, 3) : new ArrayList<>(catalogo);
        }

        List<Musica> recomendadas = catalogo.stream()
                .filter(m -> generosOuvidos.contains(m.getGenero()))
                .filter(m -> !usuario.getHistorico().contains(m))
                .collect(Collectors.toList());

        System.out.println("Recomendacoes baseadas nos generos: " + generosOuvidos);
        return recomendadas.size() > 5 ? recomendadas.subList(0, 5) : recomendadas;
    }

    public static void exibirRecomendacoes(Usuario usuario, List<Musica> catalogo) {
        List<Musica> recomendadas = recomendar(usuario, catalogo);
        System.out.println("\nRecomendacoes para " + usuario.getNome() + ":");
        if (recomendadas.isEmpty()) {
            System.out.println("   Nenhuma recomendacao disponivel no momento.");
        } else {
            for (int i = 0; i < recomendadas.size(); i++) {
                System.out.println("   " + (i + 1) + ". " + recomendadas.get(i).getDescricao());
            }
        }
    }
}
