import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ZappingTest {

    private Zapping zapping;

    @BeforeEach
    void setUp() {
        zapping = new Zapping();
    }

    @Test
    void testOrigen0Destino0() {
        assertEquals(0, zapping.calcularClics(0, 0));
    }

    @Test
    void testOrigen1Destino2() {
        assertEquals(1, zapping.calcularClics(1, 2));
    }

    @Test
    void testOrigen10Destino30() {
        assertEquals(20, zapping.calcularClics(10, 30));
    }

    @Test
    void testOrigen2Destino99() {
        assertEquals(2, zapping.calcularClics(2, 99));
    }

    @Test
    void testOrigen5Destino63() {
        assertEquals(41, zapping.calcularClics(5, 63));
    }

    @Test
    void testOrigen63Destino5() {
        assertEquals(41, zapping.calcularClics(63, 5));
    }

    @Test
    void testOrigen1Destino51() {
        assertEquals(49, zapping.calcularClics(1, 51));
    }
}