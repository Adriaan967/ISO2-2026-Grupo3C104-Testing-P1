import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Casos de prueba diseñados en el Paso 2 para calcularPrecio.
 * entrada y salida valen null o !null; la salida es ENTRADA + minutos.
 * La columna dias se mantiene como en el documento, pero no se usa porque
 * el metodo la calcula a partir de los minutos (algunos valores no son realizables).
 * EXC_NULA = "Fecha nula", EXC_ORDEN = "Salida anterior a entrada".
 */
class Problema1Test {

    private static final LocalDateTime ENTRADA = LocalDateTime.of(2026, 11, 24, 10, 0);
    private static final double DELTA = 0.001;

    private final CalculadoraAparcamiento problema = new CalculadoraAparcamiento();

    private void comprobar(String entrada, String salida, long minutos, String esperado) {
        LocalDateTime fEntrada = entrada.equals("null") ? null : ENTRADA;
        LocalDateTime fSalida = salida.equals("null") ? null : ENTRADA.plusMinutes(minutos);

        if (esperado.startsWith("EXC")) {
            IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                    () -> problema.calcularPrecio(fEntrada, fSalida));
            String mensaje = esperado.equals("EXC_NULA") ? "Fecha nula" : "Salida anterior a entrada";
            assertEquals(mensaje, e.getMessage());
        } else {
            assertEquals(Double.parseDouble(esperado),
                    problema.calcularPrecio(fEntrada, fSalida), DELTA);
        }
    }

    // Each use: cada valor al menos una vez (18 casos)
    @ParameterizedTest(name = "[{index}] entrada={0} salida={1} minutos={2} dias={3} -> {4}")
    @CsvSource({
        "null, !null, -3, -2, EXC_NULA",
        "!null, null, 13, 0, EXC_NULA",
        "!null, !null, -1, -1, EXC_ORDEN",
        "!null, !null, 0, 0, 0",
        "!null, !null, 1, 0, 0",
        "!null, !null, 30, 0, 0",
        "!null, !null, 29, 0, 0",
        "!null, !null, 31, 0, 0.05",
        "!null, !null, 47, 0, 0.85",
        "!null, !null, 429, 0, 19.95",
        "!null, !null, 430, 0, 20",
        "!null, !null, 431, 0, 20",
        "!null, !null, 701, 2173, 20",
        "!null, !null, 1439, 0, 20",
        "!null, !null, 1440, 1, 20",
        "!null, !null, 1441, 1, 20.05",
        "!null, !null, 1500, 1, 23",
        "!null, !null, 5333, 4, 80"
    })
    void eachUse(String entrada, String salida, long minutos, long dias, String esperado) {
        comprobar(entrada, salida, minutos, esperado);
    }

    // Pairwise: las 208 parejas de valores (108 casos)
    @ParameterizedTest(name = "[{index}] entrada={0} salida={1} minutos={2} dias={3} -> {4}")
    @CsvSource({
        "!null, null, -3, -2, EXC_NULA",
        "!null, null, -3, 0, EXC_NULA",
        "null, !null, -3, 1, EXC_NULA",
        "null, !null, -3, 4, EXC_NULA",
        "!null, null, -3, 2173, EXC_NULA",
        "!null, null, -1, -2, EXC_NULA",
        "null, null, -1, 1, EXC_NULA",
        "null, null, -1, 2173, EXC_NULA",
        "!null, null, 0, -2, EXC_NULA",
        "null, !null, 0, -1, EXC_NULA",
        "null, !null, 0, 0, EXC_NULA",
        "null, null, 0, 4, EXC_NULA",
        "null, !null, 0, 2173, EXC_NULA",
        "!null, null, 1, -2, EXC_NULA",
        "!null, null, 1, -1, EXC_NULA",
        "!null, null, 1, 0, EXC_NULA",
        "null, null, 1, 1, EXC_NULA",
        "null, !null, 1, 4, EXC_NULA",
        "null, null, 1, 2173, EXC_NULA",
        "null, !null, 13, -2, EXC_NULA",
        "!null, null, 13, -1, EXC_NULA",
        "null, !null, 13, 0, EXC_NULA",
        "!null, null, 13, 1, EXC_NULA",
        "null, null, 13, 4, EXC_NULA",
        "null, !null, 13, 2173, EXC_NULA",
        "null, !null, 29, -2, EXC_NULA",
        "null, !null, 29, -1, EXC_NULA",
        "!null, null, 29, 0, EXC_NULA",
        "null, !null, 29, 1, EXC_NULA",
        "null, null, 29, 4, EXC_NULA",
        "!null, null, 30, -2, EXC_NULA",
        "null, null, 30, -1, EXC_NULA",
        "null, null, 30, 0, EXC_NULA",
        "null, null, 30, 2173, EXC_NULA",
        "null, null, 31, -1, EXC_NULA",
        "!null, null, 31, 0, EXC_NULA",
        "null, !null, 31, 1, EXC_NULA",
        "!null, null, 31, 4, EXC_NULA",
        "null, null, 31, 2173, EXC_NULA",
        "null, !null, 47, -1, EXC_NULA",
        "null, !null, 47, 1, EXC_NULA",
        "!null, null, 47, 4, EXC_NULA",
        "!null, null, 429, -2, EXC_NULA",
        "null, !null, 429, -1, EXC_NULA",
        "null, !null, 429, 0, EXC_NULA",
        "null, null, 429, 1, EXC_NULA",
        "!null, null, 429, 4, EXC_NULA",
        "!null, null, 429, 2173, EXC_NULA",
        "!null, null, 430, -2, EXC_NULA",
        "null, !null, 430, -1, EXC_NULA",
        "!null, null, 430, 0, EXC_NULA",
        "null, !null, 430, 1, EXC_NULA",
        "!null, null, 430, 4, EXC_NULA",
        "!null, null, 430, 2173, EXC_NULA",
        "!null, null, 431, -2, EXC_NULA",
        "!null, null, 431, -1, EXC_NULA",
        "null, !null, 431, 0, EXC_NULA",
        "null, !null, 431, 1, EXC_NULA",
        "null, !null, 431, 2173, EXC_NULA",
        "!null, null, 701, -2, EXC_NULA",
        "null, !null, 701, -1, EXC_NULA",
        "null, null, 701, 0, EXC_NULA",
        "!null, null, 701, 1, EXC_NULA",
        "null, !null, 701, 4, EXC_NULA",
        "null, !null, 701, 2173, EXC_NULA",
        "null, !null, 1439, -2, EXC_NULA",
        "!null, null, 1439, 4, EXC_NULA",
        "!null, null, 1439, 2173, EXC_NULA",
        "!null, null, 1440, -2, EXC_NULA",
        "null, !null, 1440, -1, EXC_NULA",
        "null, null, 1440, 1, EXC_NULA",
        "null, null, 1440, 4, EXC_NULA",
        "!null, null, 1440, 2173, EXC_NULA",
        "null, null, 1441, -2, EXC_NULA",
        "!null, null, 1441, -1, EXC_NULA",
        "null, null, 1441, 0, EXC_NULA",
        "null, !null, 1441, 1, EXC_NULA",
        "null, null, 1441, 2173, EXC_NULA",
        "!null, null, 1500, -2, EXC_NULA",
        "null, !null, 1500, -1, EXC_NULA",
        "null, null, 1500, 4, EXC_NULA",
        "null, null, 1500, 2173, EXC_NULA",
        "null, null, 5333, -2, EXC_NULA",
        "null, null, 5333, -1, EXC_NULA",
        "!null, null, 5333, 1, EXC_NULA",
        "null, null, 5333, 4, EXC_NULA",
        "null, !null, 5333, 2173, EXC_NULA",
        "!null, !null, -3, -1, EXC_ORDEN",
        "!null, !null, -1, -1, EXC_ORDEN",
        "!null, !null, -1, 0, EXC_ORDEN",
        "!null, !null, -1, 4, EXC_ORDEN",
        "!null, !null, 0, 1, 0",
        "!null, !null, 29, 2173, 0",
        "!null, !null, 30, 1, 0",
        "!null, !null, 30, 4, 0",
        "!null, !null, 31, -2, 0.05",
        "!null, !null, 47, -2, 0.85",
        "!null, !null, 47, 0, 0.85",
        "!null, !null, 47, 2173, 0.85",
        "!null, !null, 431, 4, 20",
        "!null, !null, 1439, -1, 20",
        "!null, !null, 1439, 0, 20",
        "!null, !null, 1439, 1, 20",
        "!null, !null, 1440, 0, 20",
        "!null, !null, 1441, 4, 20.05",
        "!null, !null, 1500, 0, 23",
        "!null, !null, 1500, 1, 23",
        "!null, !null, 5333, 0, 80"
    })
    void pairwise(String entrada, String salida, long minutos, long dias, String esperado) {
        comprobar(entrada, salida, minutos, esperado);
    }

    // Cobertura de decisiones y MC/DC. Solo cambia la 1a comprobacion
    // (entrada == null || salida == null), que necesita el caso entrada null.
    @ParameterizedTest(name = "[{index}] entrada={0} salida={1} minutos={2} dias={3} -> {4}")
    @CsvSource({
        "!null, !null, 1440, 1, 20",
        "!null, null, 0, 0, EXC_NULA",
        "null, !null, 0, 0, EXC_NULA",
        "!null, !null, -1440, -1, EXC_ORDEN",
        "!null, !null, 45, 0, 0.75",
        "!null, !null, 22, 0, 0",
        "!null, !null, 4333, 3, 60.65"
    })
    void decisionesYMcdc(String entrada, String salida, long minutos, long dias, String esperado) {
        comprobar(entrada, salida, minutos, esperado);
    }
}