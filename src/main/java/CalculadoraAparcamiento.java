
import java.time.Duration;
import java.time.LocalDateTime;

public class CalculadoraAparcamiento {

    public double calcularPrecio(LocalDateTime entrada, LocalDateTime salida) {

        if (entrada == null || salida == null) {
            throw new IllegalArgumentException("Las fechas no pueden ser nulas");
        }

        if (salida.isBefore(entrada)) {
            throw new IllegalArgumentException("La salida no puede ser anterior a la entrada");
        }

        long minutos = Duration.between(entrada, salida).toMinutes();
        double precio = 0;
        boolean primerDia = true;

        // Calculamos el precio por periodos de 24 horas
        while (minutos > 0) {

            long minutosDia = Math.min(minutos, 1440);
            long minutosCobrar = minutosDia;

            // Los primeros 30 minutos son gratuitos
            if (primerDia) {
                minutosCobrar = Math.max(0, minutosDia - 30);
                primerDia = false;
            }

            // Máximo de 20 euros por cada periodo de 24 horas
            precio += Math.min(minutosCobrar * 0.05, 20);

            minutos -= minutosDia;
        }

        return Math.round(precio * 100.0) / 100.0;
    }
}
