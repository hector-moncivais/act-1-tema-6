package com.eddy.main;

import javax.swing.JOptionPane;

public class manipulaciondetexto {

    public static void main(String[] args) {
        // 1. Solicitar el texto largo al usuario
        String texto = JOptionPane.showInputDialog(
                null,
                "Ingresa un texto largo:",
                "Contador de Palabras",
                JOptionPane.QUESTION_MESSAGE
        );

        // Validar que el usuario no haya cancelado ni dejado vacío
        if (texto == null || texto.trim().isEmpty()) {
            return;
        }

        String palabraBuscada = "ingeniería";
        int contador = 0;

        // 2. Dividir el texto en palabras usando espacios y signos de puntuación como separadores
        // La expresión regular "[^a-zA-ZáéíóúÁÉÍÓÚñÑ]+" separa por cualquier carácter que NO sea una letra
        String[] palabras = texto.split("[^a-zA-ZáéíóúÁÉÍÓÚñÑ]+");

        // 3. Recorrer cada palabra y comparar ignorando mayúsculas/minúsculas
        for (String palabra : palabras) {
            if (palabra.equalsIgnoreCase(palabraBuscada)) {
                contador++;
            }
        }

        // 4. Mostrar el resultado en pantalla
        String mensaje = "La palabra \"" + palabraBuscada + "\" aparece " + contador + " "
                       + (contador == 1 ? "vez" : "veces") + " en el texto.";

        JOptionPane.showMessageDialog(
                null,
                mensaje,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}


