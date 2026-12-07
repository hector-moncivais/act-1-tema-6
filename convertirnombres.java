package com.eddy.main;

import javax.swing.JOptionPane;

public class convertirnombres {

    public static void main(String[] args) {
        // Ciclo infinito que se repetirá hasta que el usuario escriba "salir" o cierre la ventana
        while (true) {
            // 1. Solicitar el nombre completo al usuario
            String nombre = JOptionPane.showInputDialog(
                    null,
                    "Ingresa un nombre completo en minúsculas\n(o escribe \"salir\" para terminar):",
                    "Conversor a Mayúsculas",
                    JOptionPane.QUESTION_MESSAGE
            );

            // 2. Validar si el usuario presionó "Cancelar" o cerró la ventana
            if (nombre == null) {
                break; // Sale del ciclo y termina el programa
            }

            // Limpiar espacios innecesarios al inicio y al final
            nombre = nombre.trim();

            // 3. Verificar si el usuario escribió "salir" (ignorando mayúsculas/minúsculas)
            if (nombre.equalsIgnoreCase("salir")) {
                JOptionPane.showMessageDialog(
                        null,
                        "Programa finalizado.",
                        "Salida",
                        JOptionPane.INFORMATION_MESSAGE
                );
                break; // Rompe el ciclo y finaliza
            }

            // Validar que no haya dejado el campo vacío antes de convertir
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "Por favor, ingresa un nombre válido.",
                        "Campo vacío",
                        JOptionPane.WARNING_MESSAGE
                );
                continue; // Vuelve al inicio del ciclo
            }

            // 4. Convertir el nombre a mayúsculas
            String nombreMayusculas = nombre.toUpperCase();

            // 5. Mostrar el resultado
            JOptionPane.showMessageDialog(
                    null,
                    "Nombre en mayúsculas:\n" + nombreMayusculas,
                    "Resultado",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}

