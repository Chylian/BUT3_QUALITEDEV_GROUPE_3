package modele;

import org.junit.Before;
import org.junit.Test;
import strategie.VolAxeParAxe;
import strategie.VolDiagonal;

import static enumerations.EDirection.NORTH;
import static org.junit.Assert.*;

public class TestDrone {

    private Perimetre perimetre;

    @Before
    public void setUp() {
        perimetre = new Perimetre(5, 5, 3);
    }

    @Test
    public void testDroneDemarreAuSol() {
        Drone drone = new Drone(perimetre, 2, 3, NORTH, new VolAxeParAxe());
        assertEquals(new Position3D(2, 3, 0), drone.getPosition());
        assertEquals(new Position3D(2, 3, 0), drone.getPositionDepart());
        assertFalse(drone.isEnVol());
        assertEquals(NORTH, drone.getSens());
        assertSame(perimetre, drone.getPerimetre());
        assertEquals(1, drone.getTrajet().size());
        assertEquals("Drone en (2, 3, 0), orienté NORTH, au sol", drone.toString());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDepartHorsPerimetreInterdit() {
        new Drone(perimetre, 6, 0, NORTH, new VolAxeParAxe());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPerimetreNullInterdit() {
        new Drone(null, 0, 0, NORTH, new VolAxeParAxe());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testOrientationNullInterdite() {
        new Drone(perimetre, 0, 0, null, new VolAxeParAxe());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testStrategieNullInterdite() {
        new Drone(perimetre, 0, 0, NORTH, null);
    }

    @Test
    public void testChangementDeStrategie() {
        Drone drone = new Drone(perimetre, 0, 0, NORTH, new VolAxeParAxe());
        drone.setStrategieVol(new VolDiagonal());
        assertTrue(drone.getStrategieVol() instanceof VolDiagonal);
    }

    @Test
    public void testSetPositionHorsPerimetreRefuseeEtPositionConservee() {
        Drone drone = new Drone(perimetre, 1, 1, NORTH, new VolAxeParAxe());
        try {
            drone.setPosition(new Position3D(1, 1, 4));
            fail("Une position hors du périmètre doit être refusée");
        } catch (IllegalArgumentException attendue) {
            assertEquals(new Position3D(1, 1, 0), drone.getPosition());
        }
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testTrajetNonModifiable() {
        new Drone(perimetre, 0, 0, NORTH, new VolAxeParAxe()).getTrajet().clear();
    }
}
