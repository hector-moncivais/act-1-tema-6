import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;

public class fecha {
 public static void main(String[] args) {
        // 1. Pedir la fecha al usuario mediante una ventana emergente
        String entrada = JOptionPane.showInputDialog(
                null, 
                "Ingresa una fecha con el formato yyyy-MM-dd (ej. 2026-12-06):", 
                "Conversión de Fechas", 
                JOptionPane.QUESTION_MESSAGE
        );

        // Validar que el usuario no haya presionado "Cancelar" o dejado vacío
        if (entrada != null && !entrada.trim().isEmpty()) {
            try {
                // 2. Convertir el texto (String) a un objeto LocalDate
                // LocalDate.parse() acepta por defecto el formato yyyy-MM-dd
                LocalDate fechaIngresada = LocalDate.parse(entrada.trim());

                // 3. Calcular una semana después y un mes antes
                LocalDate unaSemanaDespues = fechaIngresada.plusWeeks(1);
                LocalDate unMesAntes = fechaIngresada.minusMonths(1);

                // 4. Preparar el mensaje con los resultados
                String mensaje = "Fecha ingresada: " + fechaIngresada + "\n"
                               + "Una semana después: " + unaSemanaDespues + "\n"
                               + "Un mes antes: " + unMesAntes;

                // 5. Mostrar el resultado en otra ventana
                JOptionPane.showMessageDialog(
                        null, 
                        mensaje, 
                        "Resultados", 
                        JOptionPane.INFORMATION_MESSAGE
                );

            } catch (DateTimeParseException e) {
                // Manejo de error si el usuario escribe mal el formato o una fecha inválida
                JOptionPane.showMessageDialog(
                        null, 
                        "Error: Formato inválido. Asegúrate de usar yyyy-MM-dd (ejemplo: 2026-05-15).", 
                        "Error de formato", 
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}
