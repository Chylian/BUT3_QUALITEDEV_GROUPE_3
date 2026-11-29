package enumerations;

import org.junit.Test;

import static enumerations.EDirection.*;
import static org.junit.Assert.*;

public class TestEDirection {

    @Test
    public void testDecalagesSelonConventionDuTP() {
        assertEquals(0, NORTH.getDx());
        assertEquals(-1, NORTH.getDy());
        assertEquals(0, SOUTH.getDx());
        assertEquals(1, SOUTH.getDy());
        assertEquals(1, EAST.getDx());
        assertEquals(0, EAST.getDy());
        assertEquals(-1, WEST.getDx());
        assertEquals(0, WEST.getDy());
    }

    @Test
    public void testRotations() {
        assertEquals(EAST, NORTH.droite());
        assertEquals(SOUTH, EAST.droite());
        assertEquals(WEST, SOUTH.droite());
        assertEquals(NORTH, WEST.droite());
        assertEquals(WEST, NORTH.gauche());
        assertEquals(SOUTH, WEST.gauche());
        assertEquals(EAST, SOUTH.gauche());
        assertEquals(NORTH, EAST.gauche());
    }

    @Test
    public void testQuatreQuartsDeTourRamenentAuSensInitial() {
        for (EDirection sens : values()) {
            assertEquals(sens, sens.droite().droite().droite().droite());
            assertEquals(sens, sens.gauche().gauche().gauche().gauche());
            assertEquals(sens, sens.droite().gauche());
        }
    }
}
