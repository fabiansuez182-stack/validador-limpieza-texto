package com.sena.testFuncion;

import com.sena.limpiaTexto.LimpiaTexto;
import java.io.*;
import java.nio.file.*;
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

    private static final Path FILE_PATH = Paths.get("Pruebas3.txt");

    private static int ultimasExitosas = 0;
    private static int ultimasFallidas = 0;
    private static int ultimoTotalProcesadas = 0;
    private static int ultimaLineaArchivo = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            mostrarBanner();
            System.out.println("  " + ANSI_CYAN + "1." + ANSI_RESET + "  Ejecutar todas las pruebas (" + ANSI_YELLOW + "6 casos" + ANSI_RESET + ")");
            System.out.println("  " + ANSI_CYAN + "2." + ANSI_RESET + "  Agregar nueva prueba manual");
            System.out.println("  " + ANSI_CYAN + "3." + ANSI_RESET + "  Probar texto personalizado");
            System.out.println("  " + ANSI_CYAN + "4." + ANSI_RESET + "  Ver últimas estadísticas");
            System.out.println("  " + ANSI_CYAN + "5." + ANSI_RESET + "  " + ANSI_RED + "Salir" + ANSI_RESET);
            System.out.println("  " + ANSI_BLUE + "────────────────────────────────────" + ANSI_RESET);
            System.out.print("  Opción [" + ANSI_YELLOW + "1-5" + ANSI_RESET + "]: ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1 -> ejecutarTodasLasPruebas();
                case 2 -> agregarPrueba(sc);
                case 3 -> probarPersonalizado(sc);
                case 4 -> mostrarEstadisticas();
                case 5 -> System.out.println("\n  " + ANSI_GREEN + "Tu sesión ha sido finalizada !!!" + ANSI_RESET + "\n  ");
                default -> System.out.println("\n  " + ANSI_RED + "✗ Opción inválida." + ANSI_RESET);
            }

            if (opcion != 5) {
                System.out.print("\n  Presione " + ANSI_YELLOW + "ENTER" + ANSI_RESET + " para continuar...");
                sc.nextLine();
            }

        } while (opcion != 5);

        sc.close();
    }

    private static void mostrarBanner() {
        System.out.print("\n".repeat(2));
        System.out.println("  " + ANSI_CYAN + "╔══════════════════════════════════════════════════════════╗" + ANSI_RESET);
        System.out.println("  " + ANSI_CYAN + "║" + ANSI_RESET + "                    " + ANSI_BOLD + ANSI_WHITE + "✅ TESTFUNCION v1.0" + ANSI_RESET + "                    " + ANSI_CYAN + "║" + ANSI_RESET);
        System.out.println("  " + ANSI_CYAN + "║" + ANSI_RESET + "              " + ANSI_BOLD + "Suite Automatizada de Pruebas" + ANSI_RESET + "               " + ANSI_CYAN + "║" + ANSI_RESET);
        System.out.println("  " + ANSI_CYAN + "║" + ANSI_RESET + "               " + ANSI_BOLD + "para la función LimpiaTexto" + ANSI_RESET + "                " + ANSI_CYAN + "║" + ANSI_RESET);
        System.out.println("  " + ANSI_CYAN + "╚══════════════════════════════════════════════════════════╝" + ANSI_RESET);
        System.out.println();
    }

    private static void ejecutarTodasLasPruebas() {
        if (!Files.exists(FILE_PATH)) {
            System.out.println("\n  " + ANSI_RED + "✗ Error: No se encontró 'textoPruebas.txt'" + ANSI_RESET);
            return;
        }

        try {
            List<String> lineas = Files.readAllLines(FILE_PATH);
            ultimaLineaArchivo = lineas.size();

            List<String> datos = new ArrayList<>();
            for (String l : lineas) {
                if (!l.isBlank()) {
                    datos.add(l);
                }
            }

            int totalPruebas = datos.size() / 2;
            int exitosas = 0;
            int fallidas = 0;

            System.out.println("\n  " + ANSI_BOLD + ANSI_YELLOW + "╔═══════════════════════╗" + ANSI_RESET + "\n");

            for (int i = 0; i < datos.size(); i += 2) {
                if (i + 1 >= datos.size()) break;

                int num = (i / 2) + 1;
                String entrada = unescape(datos.get(i));
                String esperado = unescape(datos.get(i + 1));
                String obtenido = LimpiaTexto.limpiar(entrada);

                boolean paso = obtenido.equals(esperado);
                if (paso) {
                    exitosas++;
                    System.out.printf("  %s%2d%s %s✓%s%n", ANSI_YELLOW, num, ANSI_RESET, ANSI_GREEN, ANSI_RESET);
                } else {
                    fallidas++;
                    System.out.printf("  %s%2d%s %s✗%s  Entrada: \"%s\"%n",
                            ANSI_YELLOW, num, ANSI_RESET, ANSI_RED, ANSI_RESET, escape(entrada));
                    System.out.printf("          %sEsperado:%s \"%s\"  %sObtenido:%s \"%s\"%n",
                            ANSI_CYAN, ANSI_RESET, escape(esperado),
                            ANSI_MAGENTA, ANSI_RESET, escape(obtenido));
                }
            }

            ultimasExitosas = exitosas;
            ultimasFallidas = fallidas;
            ultimoTotalProcesadas = totalPruebas;

            double porcentaje = totalPruebas > 0 ? (exitosas * 100.0 / totalPruebas) : 0.0;

            System.out.println("  " + ANSI_BOLD + ANSI_YELLOW + "╚═══════════════════════╝" + ANSI_RESET);
            System.out.println();
            System.out.println("  " + ANSI_BOLD + "═══ RESUMEN FINAL ═══" + ANSI_RESET);
            System.out.println("  " + ANSI_BLUE + "─────────────────────" + ANSI_RESET);
            System.out.println("  Pruebas en archivo:   " + ANSI_YELLOW + lineas.size() + ANSI_RESET + " líneas");
            System.out.println("  Pruebas ejecutadas:   " + ANSI_YELLOW + totalPruebas + ANSI_RESET);
            System.out.println("  Pruebas exitosas:     " + ANSI_GREEN + exitosas + ANSI_RESET);
            System.out.println("  Pruebas fallidas:     " + ANSI_RED + fallidas + ANSI_RESET);
            System.out.println("  Última línea procesada: " + ANSI_YELLOW + ultimaLineaArchivo + ANSI_RESET);
            System.out.printf(Locale.US, "  Porcentaje de éxito:  " + ANSI_BOLD + "%s%.2f%%%s" + ANSI_RESET + "%n",
                    porcentaje >= 90 ? ANSI_GREEN : (porcentaje >= 70 ? ANSI_YELLOW : ANSI_RED),
                    porcentaje, ANSI_RESET);

        } catch (IOException e) {
            System.out.println("  " + ANSI_RED + "✗ Error de lectura: " + e.getMessage() + ANSI_RESET);
        }
    }

    private static void agregarPrueba(Scanner sc) {
        System.out.println("\n  " + ANSI_BOLD + ANSI_GREEN + "═══ AGREGAR NUEVA PRUEBA ═══" + ANSI_RESET);
        System.out.println("  (" + ANSI_YELLOW + "ENTER vacío en cualquier campo = cancelar" + ANSI_RESET + ")\n");

        System.out.print("  Ingrese el texto de " + ANSI_CYAN + "entrada" + ANSI_RESET + ": ");
        String entrada = sc.nextLine();
        if (entrada.isEmpty()) {
            System.out.println("  " + ANSI_YELLOW + "← Operación cancelada." + ANSI_RESET);
            return;
        }

        System.out.print("  Ingrese el resultado " + ANSI_CYAN + "esperado" + ANSI_RESET + ": ");
        String esperado = sc.nextLine();
        if (esperado.isEmpty()) {
            System.out.println("  " + ANSI_YELLOW + "← Operación cancelada." + ANSI_RESET);
            return;
        }

        String resultado = LimpiaTexto.limpiar(entrada);
        boolean coincide = resultado.equals(esperado);

        System.out.println("\n  " + ANSI_BOLD + "Validación:" + ANSI_RESET);
        System.out.println("    Entrada:   \"" + escape(entrada) + "\"");
        System.out.println("    Esperado:  \"" + escape(esperado) + "\"");
        System.out.println("    Obtenido:  \"" + escape(resultado) + "\"");

        if (coincide) {
            System.out.println("    Estado:    " + ANSI_GREEN + "✓ Coincide" + ANSI_RESET);
        } else {
            System.out.println("    Estado:    " + ANSI_RED + "✗ No coincide" + ANSI_RESET);
        }

        System.out.print("\n  ¿Guardar en " + ANSI_YELLOW + "textoPruebas.txt" + ANSI_RESET + "? (" + ANSI_GREEN + "s" + ANSI_RESET + "/" + ANSI_RED + "n" + ANSI_RESET + "): ");
            String confirmacion = sc.nextLine().trim().toLowerCase();

            if (confirmacion.equals("s") || confirmacion.equals("si") || confirmacion.equals("y") || confirmacion.equals("yes")) {
                try {
                    String sep = System.lineSeparator();
                    String bloque = entrada + sep + esperado + sep + sep;
                    Files.writeString(FILE_PATH, bloque, StandardOpenOption.APPEND, StandardOpenOption.CREATE);
                    System.out.println("  " + ANSI_GREEN + "✓ Prueba guardada exitosamente." + ANSI_RESET);
                } catch (IOException e) {
                    System.out.println("  " + ANSI_RED + "✗ Error al guardar: " + e.getMessage() + ANSI_RESET);
                }
        } else {
            System.out.println("  " + ANSI_YELLOW + "← Prueba NO guardada." + ANSI_RESET);
        }
    }

    private static void probarPersonalizado(Scanner sc) {
        System.out.println("\n  " + ANSI_BOLD + ANSI_MAGENTA + "═══ PROBAR TEXTO PERSONALIZADO ═══" + ANSI_RESET);
        System.out.println("  Ingrese texto y vea el resultado de LimpiaTexto");
        System.out.println("  (" + ANSI_YELLOW + "ENTER vacío = volver" + ANSI_RESET + ")\n");

        while (true) {
            System.out.print("  " + ANSI_CYAN + "❯ " + ANSI_RESET);
            String input = sc.nextLine();

            if (input.isEmpty()) {
                System.out.println("  " + ANSI_YELLOW + "← Volviendo al menú..." + ANSI_RESET);
                return;
            }

            String resultado = LimpiaTexto.limpiar(input);
            System.out.println("  " + ANSI_GREEN + "Resultado:" + ANSI_RESET + " \"" + resultado + "\"");

            System.out.print("  ¿Desea comparar con un valor esperado? (" + ANSI_GREEN + "s" + ANSI_RESET + "/" + ANSI_RED + "n" + ANSI_RESET + "): ");
            String respuesta = sc.nextLine().trim().toLowerCase();

            if (respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("y") || respuesta.equals("yes")) {
                System.out.print("  Ingrese valor " + ANSI_CYAN + "esperado" + ANSI_RESET + ": ");
                String esperado = sc.nextLine();
                if (resultado.equals(esperado)) {
                    System.out.println("  " + ANSI_GREEN + "✓ Coinciden exactamente." + ANSI_RESET);
                } else {
                    System.out.println("  " + ANSI_RED + "✗ Difieren." + ANSI_RESET);
                    System.out.println("    Esperado: \"" + escape(esperado) + "\"");
                    System.out.println("    Obtenido: \"" + escape(resultado) + "\"");
                }
            }
            System.out.println();
        }
    }

    private static void mostrarEstadisticas() {
        System.out.println("\n  " + ANSI_BOLD + ANSI_BLUE + "═══ ÚLTIMAS ESTADÍSTICAS ═══" + ANSI_RESET);
        if (ultimoTotalProcesadas == 0 && ultimasExitosas == 0 && ultimasFallidas == 0) {
            System.out.println("  " + ANSI_YELLOW + "Aún no se ha ejecutado ninguna prueba." + ANSI_RESET);
            return;
        }
        double pct = ultimoTotalProcesadas > 0 ? (ultimasExitosas * 100.0 / ultimoTotalProcesadas) : 0;
        System.out.println("  Ejecutadas: " + ANSI_YELLOW + ultimoTotalProcesadas + ANSI_RESET);
        System.out.println("  Exitosas:   " + ANSI_GREEN + ultimasExitosas + ANSI_RESET);
        System.out.println("  Fallidas:   " + ANSI_RED + ultimasFallidas + ANSI_RESET);
        System.out.println("  Líneas archivo: " + ANSI_YELLOW + ultimaLineaArchivo + ANSI_RESET);
        System.out.printf(Locale.US, "  Éxito:      %s%.2f%%%s%n",
                pct >= 90 ? ANSI_GREEN : (pct >= 70 ? ANSI_YELLOW : ANSI_RED),
                pct, ANSI_RESET);
    }

    static String unescape(String s) {
        return s.replace("\\t", "\t")
                .replace("\\r", "\r")
                .replace("\\n", "\n");
    }

    static String escape(String s) {
        return s.replace("\\", "\\\\")
                .replace("\t", "\\t")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}