
import java.time.Duration;
import java.time.LocalDateTime;

public class CalculadoraAparcamiento {

    public double calcularPrecio(LocalDateTime entrada, LocalDateTime salida) {

        if (entrada == null || salida == null) {
            throw new IllegalArgumentException("Fecha nula");
        }

        if (salida.isBefore(entrada)) {
            throw new IllegalArgumentException("Salida anterior a entrada");
        }

        long minutos = Duration.between(entrada, salida).toMinutes();

        if (minutos <= 30) {
            return 0;
        }

        long dias = minutos / 1440; // días completos de 24 h
        long resto = minutos % 1440; // minutos del último día incompleto

        if (dias == 0) {
            resto -= 30; // los 30 gratis solo cuentan una vez
        }

        return dias * 20.0 + Math.min(resto * 0.05, 20.0);
    }
}
