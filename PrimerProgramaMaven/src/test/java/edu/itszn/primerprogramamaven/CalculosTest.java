package edu.itszn.primerprogramamaven;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias de {@link Calculos}: al menos dos por cada método.
 */
public class CalculosTest {

    private static final double DELTA = 1e-9;
    private final Calculos calculos = new Calculos();

    // ---- sumatoria ----
    @Test
    public void testSumatoria1() {
        assertEquals(18.0, calculos.sumatoria(new double[]{2, 1, 9, 6}), DELTA);
    }

    @Test
    public void testSumatoria2() {
        assertEquals(-1.5, calculos.sumatoria(new double[]{2.5, -3, -1}), DELTA);
    }

    @Test
    public void testSumatoria3() {
        assertEquals(0.0, calculos.sumatoria(new double[]{}), DELTA);
    }

    // ---- promedio ----
    @Test
    public void testPromedio1() {
        assertEquals(4.5, calculos.promedio(new double[]{2, 1, 9, 6}), DELTA);
    }

    @Test
    public void testPromedio2() {
        assertEquals(-2.0, calculos.promedio(new double[]{-1, -2, -3}), DELTA);
    }

    @Test
    public void testPromedio3() {
        assertEquals(0.0, calculos.promedio(new double[]{}), DELTA);
    }

    // ---- excedenLimite ----
    @Test
    public void testExcedenLimite1() {
        assertEquals(2, calculos.excedenLimite(new double[]{2, 1, 9, 6}, 5));
    }

    @Test
    public void testExcedenLimite2() {
        // un valor igual al límite no lo excede
        assertEquals(0, calculos.excedenLimite(new double[]{5, 5, 4.9}, 5));
    }

    @Test
    public void testExcedenLimite3() {
        assertEquals(3, calculos.excedenLimite(new double[]{-1, 0, 0.5, -2}, -1.5));
    }

    // ---- invertir ----
    @Test
    public void testInvertir1() {
        assertArrayEquals(new double[]{6, 9, 1, 2}, calculos.invertir(new double[]{2, 1, 9, 6}), DELTA);
    }

    @Test
    public void testInvertir2() {
        assertArrayEquals(new double[]{7.5}, calculos.invertir(new double[]{7.5}), DELTA);
    }

    @Test
    public void testInvertir3() {
        assertArrayEquals(new double[]{}, calculos.invertir(new double[]{}), DELTA);
    }

    // ---- absolutos ----
    @Test
    public void testAbsoluto1() {
        assertArrayEquals(new double[]{2, 3, 4, 5}, calculos.absolutos(new double[]{2, -3, -4, 5}), DELTA);
    }

    @Test
    public void testAbsoluto2() {
        assertArrayEquals(new double[]{0, 1.5, 8}, calculos.absolutos(new double[]{0, -1.5, -8}), DELTA);
    }

    @Test
    public void testAbsoluto3() {
        assertArrayEquals(new double[]{3.25, 3.25}, calculos.absolutos(new double[]{-3.25, 3.25}), DELTA);
    }
}
