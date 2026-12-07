package com.eddy.main;

import javax.swing.JOptionPane;

public class comparaciondecadenas {

    public static void main(String[] args) {
        // 1. Solicitar la primera cadena de texto
        String cadena1 = JOptionPane.showInputDialog(
                null,
                "Ingresa la primera cadena de texto:",
                "Comparador de Textos",
                JOptionPane.QUESTION_MESSAGE
        );

        // Validar que no se haya presionado "Cancelar" en la primera ventana
        if (cadena1 == null) {
            return;
        }

        // 2. Solicitar la segunda cadena de texto
        String cadena2 = JOptionPane.showInputDialog(
                null,
                "Ingresa la segunda cadena de texto:",
                "Comparador de Textos",
                JOptionPane.QUESTION_MESSAGE
        );

        // Validar que no se haya presionado "Cancelar" en la segunda ventana
        if (cadena2 == null) {
            return;
        }

        // 3. Comparar si tienen la misma longitud
        boolean mismaLongitud = (cadena1.length() == cadena2.length());
        String resultadoLongitud = mismaLongitud
                ? "SÍ tienen la misma longitud (" + cadena1.length() + " caracteres)."
                : "NO tienen la misma longitud (" + cadena1.length() + " vs " + cadena2.length() + " caracteres).";

        // 4. Comparar si el contenido es exactamente igual
        boolean mismoContenido = cadena1.equals(cadena2);
        String resultadoContenido = mismoContenido
                ? "SÍ tienen el mismo contenido."
                : "NO tienen el mismo contenido.";

        // 5. Construir y mostrar el mensaje final
        String mensajeFinal = "Texto 1: \"" + cadena1 + "\"\n"
                            + "Texto 2: \"" + cadena2 + "\"\n\n"
                            + "Longitud: " + resultadoLongitud + "\n"
                            + "Contenido: " + resultadoContenido;

        JOptionPane.showMessageDialog(
                null,
                mensajeFinal,
                "Resultados de la Comparación",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}

