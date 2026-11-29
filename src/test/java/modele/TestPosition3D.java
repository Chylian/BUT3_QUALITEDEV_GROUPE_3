package modele;

import org.junit.Test;

import static org.junit.Assert.*;

public class TestPosition3D {

    @Test
    public void testDecalerRenvoieUneNouvellePosition() {
        Position3D origine = new Position3D(1, 2, 3);
        Position3D decalee = origine.decaler(1, -1, 2);
        assertEquals(new Position3D(2, 1, 5), decalee);
        assertEquals(new Position3D(1, 2, 3), origine);
    }

    @Test
    public void testEgaliteEtHashCode() {
        Position3D a = new Position3D(4, 5, 6);
        Position3D b = new Position3D(4, 5, 6);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertEquals(a, a);
        assertFalse(a.equals(new Position3D(4, 5, 7)));
        assertFalse(a.equals(new Position3D(4, 6, 6)));
        assertFalse(a.equals(new Position3D(3, 5, 6)));
        assertFalse(a.equals(null));
        assertFalse(a.equals("(4, 5, 6)"));
    }

    @Test
    public void testEstAuSol() {
        assertTrue(new Position3D(3, 3, 0).estAuSol());
        assertFalse(new Position3D(3, 3, 1).estAuSol());
    }

    @Test
    public void testToString() {
        assertEquals("(1, 2, 3)", new Position3D(1, 2, 3).toString());
    }
}
