package src;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    private Calculadora calc = new Calculadora();

    @Test
    public void testSomar() {
        assertEquals(5, (int) calc.somar(2, 3));
        assertEquals(0, calc.somar(-2, 2));
    }

    @Test
    public void testSubtrair() {
        assertEquals(2, calc.subtrair(5, 3));
        assertEquals(-4, calc.subtrair(2, 6));
    }

    @Test
    public void testMultiplicar() {
        assertEquals(6, calc.multiplicar(2, 3));
        assertEquals(-12, calc.multiplicar(3, -4));
    }

    @Test
    public void testDividir() {
        assertEquals(2, calc.dividir(10, 5));
        assertEquals(-2, calc.dividir(10, -5));
    }

    @Test
    public void testDivisaoPorZero() {
        Exception exception = assertThrows(ArithmeticException.class, () -> {
            calc.dividir(5, 0);
        });
        assertEquals("Divisão por zero não é permitida.", exception.getMessage());
    }
}
