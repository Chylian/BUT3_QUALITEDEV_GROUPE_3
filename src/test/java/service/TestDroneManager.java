package service;

import exceptions.DeplacementException;
import modele.Drone;
import modele.Perimetre;
import modele.Position3D;
import org.junit.Test;
import strategie.VolAxeParAxe;

import static enumerations.ECommandeDrone.*;
import static enumerations.EDirection.NORTH;
import static org.junit.Assert.*;

public class TestDroneManager {

    @Test(expected = IllegalArgumentException.class)
    public void testDroneObligatoire() {
        new DroneManager(null);
    }

    @Test
    public void testSuiteDeCommandesInterrompueALaPremiereErreur() throws DeplacementException {
        Drone drone = new Drone(new Perimetre(5, 5, 2), 0, 0, NORTH, new VolAxeParAxe());
        DroneManager manager = new DroneManager(drone);
        try {
            manager.executer(DECOLLER, MONTER, MONTER, PIVOTER_DROITE);
            fail("La deuxième montée dépasse le plafond");
        } catch (DeplacementException attendue) {
            assertEquals(new Position3D(0, 0, 2), drone.getPosition());
            assertEquals(NORTH, drone.getSens());
        }
    }

    @Test
    public void testScenarioCompletDeVol() throws DeplacementException {
        Drone drone = new Drone(new Perimetre(10, 10, 5), 1, 1, NORTH, new VolAxeParAxe());
        DroneManager manager = new DroneManager(drone);
        manager.executer(DECOLLER, MONTER, PIVOTER_DROITE, AVANCER, DIAGONALE_DROITE, STATIONNAIRE);
        assertEquals(new Position3D(3, 2, 2), drone.getPosition());
        manager.allerVers(9, 9, 5);
        assertEquals(new Position3D(9, 9, 5), drone.getPosition());
        manager.executer(RETOUR_BASE);
        assertEquals(new Position3D(1, 1, 0), drone.getPosition());
        assertFalse(drone.isEnVol());
    }
}
