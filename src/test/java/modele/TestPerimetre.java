package modele;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestPerimetre {

    private Perimetre perimetre;

    @Before
    public void setUp() {
        perimetre = new Perimetre(5, 4, 3);
    }

    @Test
    public void testLimitesIncluses() {
        assertTrue(perimetre.contient(new Position3D(0, 0, 0)));
        assertTrue(perimetre.contient(new Position3D(5, 4, 3)));
        assertEquals(5, perimetre.getXMax());
        assertEquals(4, perimetre.getYMax());
        assertEquals(3, perimetre.getZMax());
    }

    @Test
    public void testPositionsHorsPerimetre() {
        assertFalse(perimetre.contient(new Position3D(-1, 0, 0)));
        assertFalse(perimetre.contient(new Position3D(0, -1, 0)));
        assertFalse(perimetre.contient(new Position3D(0, 0, -1)));
        assertFalse(perimetre.contient(new Position3D(6, 0, 0)));
        assertFalse(perimetre.contient(new Position3D(0, 5, 0)));
        assertFalse(perimetre.contient(new Position3D(0, 0, 4)));
        assertFalse(perimetre.contient(null));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testXNegatifInterdit() {
        new Perimetre(-1, 5, 5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testYNegatifInterdit() {
        new Perimetre(5, -1, 5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPerimetreSansAltitudeInterdit() {
        new Perimetre(5, 5, 0);
    }
}
