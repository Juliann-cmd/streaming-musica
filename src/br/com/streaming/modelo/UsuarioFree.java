package br.com.streaming.modelo;

public class UsuarioFree extends Usuario {
    private static final int LIMITE_DOWNLOADS = 0;
    private int anunciosExibidos;

    public UsuarioFree(String id, String nome, String email) {
        super(id, nome, email);
        this.anunciosExibidos = 0;
    }

    @Override
    public String getTipoPlano() { return "FREE"; }

    @Override
    public int getLimiteDownloads() { return LIMITE_DOWNLOADS; }

    @Override
    public boolean podeOuvirSemAnuncios() { return false; }

    public void exibirAnuncio() {
        anunciosExibidos++;
        System.out.println("[ANUNCIO #" + anunciosExibidos + "] Assine o Premium e ouca sem anuncios!");
    }

    public int getAnunciosExibidos() { return anunciosExibidos; }

    @Override
    public void exibirPerfil() {
        super.exibirPerfil();
        System.out.println("   Downloads: nao disponivel no plano Free");
        System.out.println("   Anuncios exibidos: " + anunciosExibidos);
    }
}
