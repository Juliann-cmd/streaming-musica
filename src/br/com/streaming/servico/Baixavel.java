package br.com.streaming.servico;

public interface Baixavel {
    void baixar();
    boolean isBaixado();
    double getTamanhoMB();
}
