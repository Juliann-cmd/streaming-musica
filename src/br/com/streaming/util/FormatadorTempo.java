package br.com.streaming.util;

public class FormatadorTempo {

    public static String formatar(int segundos) {
        if (segundos < 0) return "00:00";
        int horas = segundos / 3600;
        int minutos = (segundos % 3600) / 60;
        int segs = segundos % 60;
        if (horas > 0) {
            return String.format("%02d:%02d:%02d", horas, minutos, segs);
        }
        return String.format("%02d:%02d", minutos, segs);
    }

    public static int parsear(String tempo) {
        String[] partes = tempo.split(":");
        if (partes.length == 2) {
            return Integer.parseInt(partes[0]) * 60 + Integer.parseInt(partes[1]);
        } else if (partes.length == 3) {
            return Integer.parseInt(partes[0]) * 3600
                    + Integer.parseInt(partes[1]) * 60
                    + Integer.parseInt(partes[2]);
        }
        throw new IllegalArgumentException("Formato invalido: " + tempo);
    }
}
