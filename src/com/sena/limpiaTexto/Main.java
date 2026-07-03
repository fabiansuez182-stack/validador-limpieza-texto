package com.sena.limpiaTexto;

import java.util.*;

public class Main {

    private static final String ANSI_RESET   = "\u001B[0m";
    private static final String ANSI_BOLD    = "\u001B[1m";
    private static final String ANSI_CYAN    = "\u001B[36m";
    private static final String ANSI_GREEN   = "\u001B[32m";
    private static final String ANSI_YELLOW  = "\u001B[33m";
    private static final String ANSI_RED     = "\u001B[31m";
    private static final String ANSI_BLUE    = "\u001B[34m";
    private static final String ANSI_MAGENTA = "\u001B[35m";
    private static final String ANSI_WHITE   = "\u001B[37m";

    private static final String[][] EJEMPLOS = {
        {"   jUaN      pÉrez\t\nGARCIA   ", "Juan Pérez Garcia"},
        {"  hOLA   MUNDO  ", "Hola Mundo"},
        {"HELLO WORLD", "Hello World"},
        {"  hello   world  ", "Hello World"},
        {"a", "A"},
        {"", ""},
        {"     ", ""},
        {"\t", ""},
        {"\t\n\r\t", ""},
        {"\t  \n  \r\t", ""},
        {"  eJEMPLO  ", "Ejemplo"},
        {"JUAN", "Juan"},
        {"  pÉREZ  ", "Pérez"},
        {"\tgARCIA\n", "Garcia"},
        {"  mARÍA  ", "María"},
        {"\t\tHOLA\t\tMUNDO\t\t", "Hola Mundo"},
        {"\tjUaN\t\npÉrez\nGARCIA\t", "Juan Pérez Garcia"},
        {"linea1\nlinea2", "Linea1 Linea2"},
        {"  MÉDICO   cirujano  ", "Médico Cirujano"},
        {"  jOSÉ   MANUEL\tRODRÍGUEZ\n  ", "José Manuel Rodríguez"},
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            mostrarBanner();
            System.out.println("  " + ANSI_CYAN + "1." + ANSI_RESET + "  Ejemplos predefinidos (" + ANSI_YELLOW + "20 casos" + ANSI_RESET + ")");
            System.out.println("  " + ANSI_CYAN + "2." + ANSI_RESET + "  Limpiar texto personalizado");
            System.out.println("  " + ANSI_CYAN + "3." + ANSI_RESET + "  " + ANSI_RED + "Salir" + ANSI_RESET);
            System.out.println("  " + ANSI_BLUE + "────────────────────────────────────" + ANSI_RESET);
            System.out.print("  Opción [" + ANSI_YELLOW + "1-3" + ANSI_RESET + "]: ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1 -> mostrarEjemplos();
                case 2 -> interactivo(sc);
                case 3 -> System.out.println("\n  " + ANSI_GREEN + "Tu sesión ha sido finalizada !!!" + ANSI_RESET + "\n  ");
                default -> System.out.println("\n  " + "\n  " + ANSI_RED + "✗ Opción inválida. Intenta de nuevo !!!" + ANSI_RESET);
            }

            if (opcion != 3) {
                System.out.print("\n  Presiona " + ANSI_YELLOW + "ENTER" + ANSI_RESET + " para continuar ... ");
                sc.nextLine();
            }

        } while (opcion != 3);

        sc.close();
    }

    private static void mostrarBanner() {
        System.out.print("\n".repeat(2));
        System.out.println("  " + ANSI_CYAN + "╔══════════════════════════════════════════════════════════╗" + ANSI_RESET);
        System.out.println("  " + ANSI_CYAN + "║" + ANSI_RESET + "                   " + ANSI_BOLD + ANSI_WHITE + "🧹 LIMPIATEXTO v1.0" + ANSI_RESET + "                " + ANSI_CYAN + "    ║" + ANSI_RESET);
        System.out.println("  " + ANSI_CYAN + "║" + ANSI_RESET + "           " + ANSI_BOLD + "Normalización Inteligente de Cadenas" + ANSI_RESET + "     " + ANSI_CYAN + "      ║" + ANSI_RESET);
        System.out.println("  " + ANSI_CYAN + "╚══════════════════════════════════════════════════════════╝" + ANSI_RESET);
        System.out.println();
    }

    private static void mostrarEjemplos() {
        System.out.println("\n  " + "\n  " + ANSI_BOLD + ANSI_YELLOW + "╔════════════════ 20 EJEMPLOS PREDEFINIDOS ════════════════╗" + ANSI_RESET);
        System.out.println();

        for (int i = 0; i < EJEMPLOS.length; i++) {
            String entrada = EJEMPLOS[i][0];
            String esperado = EJEMPLOS[i][1];
            String obtenido = LimpiaTexto.limpiar(entrada);
            boolean pasó = obtenido.equals(esperado);

            System.out.printf("  %s%2d%s  Entrada:  %s\"%s\"%s%n",
                    ANSI_YELLOW, i + 1, ANSI_RESET,
                    ANSI_BLUE, escapar(entrada), ANSI_RESET);
            System.out.printf("        Salida:   \"%s\"%s  %s%n",
                    obtenido,
                    pasó ? (ANSI_GREEN + " ✓") : (ANSI_RED + " ✗ (esperado: \"" + esperado + "\")"),
                    ANSI_RESET);
            System.out.println();
        }

        System.out.println("  " + ANSI_BOLD + ANSI_YELLOW + "╚══════════════════════════════════════════════════════════╝" + ANSI_RESET);
    }

    private static void interactivo(Scanner sc) {
        System.out.println("\n  " + "\n  " + ANSI_BOLD + ANSI_GREEN + "╔════════════════════ MODO INTERACTIVO ════════════════════╗" + ANSI_RESET);
        System.out.println(ANSI_RED + "         Sí esta vacío, presiona ENTER para volver ... " + ANSI_RESET);
        System.out.println("\n  " + "Ingresa el texto para normalizar");
        System.out.println("  " + ANSI_BLUE + "────────────────────────────────────" + ANSI_RESET);

        while (true) {
            System.out.print("  " + ANSI_CYAN + "=> " + ANSI_RESET);
            String input = sc.nextLine();

            if (input.isEmpty()) {
                System.out.println("  " + ANSI_YELLOW + "← Volviendo al menú ... " + ANSI_RESET);
                return;
            }

            String resultado = LimpiaTexto.limpiar(input);
            System.out.println("\n  " + "\n  " + ANSI_GREEN + "Resultado:" + ANSI_RESET + " \"" + resultado + "\"");

            String[] pasos = depurar(input);
            System.out.println("\n  " + ANSI_MAGENTA + "Proceso:" + ANSI_RESET);
            for (int i = 0; i < pasos.length; i++) {
                System.out.println("    " + (i + 1) + ". " + pasos[i]);
            }
            System.out.println("  " + ANSI_BLUE + "────────────────────────────────────" + ANSI_RESET);
            System.out.println();
        }
    }

    private static String[] depurar(String entrada) {
        String paso1 = entrada.replaceAll("[\t\r\n]", " ");
        String paso2 = paso1.trim();
        String paso3 = paso2.replaceAll("\\s+", " ");
        String paso4 = "";
        if (!paso3.isEmpty()) {
            String[] pal = paso3.split(" ");
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < pal.length; i++) {
                if (i > 0) sb.append(" ");
                String p = pal[i];
                if (!p.isEmpty()) {
                    sb.append(Character.toUpperCase(p.charAt(0)));
                    if (p.length() > 1) sb.append(p.substring(1).toLowerCase());
                }
            }
            paso4 = sb.toString();
        }
        return new String[]{
            "Reemplazar \\t\\r\\n por espacio → \"" + escapar(paso1) + "\"",
            "Trim                          → \"" + escapar(paso2) + "\"",
            "Colapsar espacios múltiples   → \"" + escapar(paso3) + "\"",
            "Formato Nombre Propio         → \"" + escapar(paso4) + "\""
        };
    }

    static String escapar(String s) {
        return s.replace("\\", "\\\\")
                .replace("\t", "\\t")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}