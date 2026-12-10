
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class AplicacionAparcamiento {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        CalculadoraAparcamiento calculadora = new CalculadoraAparcamiento();

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        System.out.println("CALCULADORA DE APARCAMIENTO");
        System.out.println("Formato de fecha: 2026-12-10 10:30");

        try {
            System.out.print("Fecha y hora de entrada: ");
            String textoEntrada = teclado.nextLine();

            System.out.print("Fecha y hora de salida: ");
            String textoSalida = teclado.nextLine();

            LocalDateTime entrada = LocalDateTime.parse(textoEntrada, formato);
            LocalDateTime salida = LocalDateTime.parse(textoSalida, formato);

            double precio = calculadora.calcularPrecio(entrada, salida);

            System.out.printf("Precio del aparcamiento: %.2f euros%n", precio);

        } catch (DateTimeParseException e) {
            System.out.println("Error: formato de fecha incorrecto.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        teclado.close();
    }
}
