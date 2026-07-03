package com.sena.limpiaTexto;

public class LimpiaTexto {

    public static String limpiar(String entrada) {
        if (entrada == null) {
            return "";
        }

        String resultado = entrada;

        resultado = resultado.replaceAll("[\t\r\n]", " ");

        resultado = resultado.trim();

        resultado = resultado.replaceAll("\\s+", " ");

        if (resultado.isEmpty()) {
            return "";
        }

        String[] palabras = resultado.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabras.length; i++) {
            if (i > 0) {
                sb.append(" ");
            }
            String palabra = palabras[i];
            if (!palabra.isEmpty()) {
                sb.append(Character.toUpperCase(palabra.charAt(0)));
                if (palabra.length() > 1) {
                    sb.append(palabra.substring(1).toLowerCase());
                }
            }
        }

        return sb.toString();
    }
}