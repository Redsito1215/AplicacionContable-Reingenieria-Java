package contable;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {
    private final Calculadora calculadora = new Calculadora();

    @ParameterizedTest
    @CsvSource({
        "125.00, 4, 500.00, 50.00, 450.00, 67.50, 517.50",
        "125.00, 2, 250.00, 12.50, 237.50, 35.63, 273.13",
        "99.99,  1,  99.99,  0.00,  99.99, 15.00, 114.99",
        "50.00,  2, 100.00,  5.00,  95.00, 14.25, 109.25",
        "499.99, 1, 499.99, 25.00, 474.99, 71.25, 546.24"
    })
    void verificaFactura(BigDecimal precio, int cantidad, BigDecimal subtotal,
            BigDecimal descuento, BigDecimal base, BigDecimal iva, BigDecimal total) {
        Factura f = calculadora.calcular(precio, cantidad);
        assertEquals(subtotal, f.subtotal);
        assertEquals(descuento, f.descuento);
        assertEquals(base, f.baseImponible);
        assertEquals(iva, f.iva);
        assertEquals(total, f.total);
    }

    @Test
    void rechazaValoresNoPositivos() {
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(BigDecimal.ZERO, 1));
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(BigDecimal.ONE, -1));
    }
}
