package strategie;

import exceptions.DeplacementException;
import modele.Drone;
import modele.Perimetre;
import modele.Position3D;
import org.junit.Test;
import service.DroneManager;

import java.util.Arrays;

import static enumerations.ECommandeDrone.*;
import static enumerations.EDirection.*;
import static org.junit.Assert.*;

public class TestStrategiesVol {

    private static final StrategieVol[] STRATEGIES = {new VolAxeParAxe(), new VolDiagonal()};

    private static Drone drone(StrategieVol strategie, int x, int y) {
        return new Drone(new Perimetre(5, 5, 3), x, y, NORTH, strategie);
    }

    // ----- Décollage, altitude, atterrissage -----

    @Test
    public void testDecollageMonteeDescenteAtterrissage() throws DeplacementException {
        for (StrategieVol strategie : STRATEGIES) {
            Drone drone = drone(strategie, 2, 2);
            DroneManager manager = new DroneManager(drone);
            manager.executer(DECOLLER);
            assertTrue(drone.isEnVol());
            assertEquals(new Position3D(2, 2, 1), drone.getPosition());
            manager.executer(MONTER, MONTER);
            assertEquals(new Position3D(2, 2, 3), drone.getPosition());
            manager.executer(DESCENDRE);
            assertEquals(new Position3D(2, 2, 2), drone.getPosition());
            manager.executer(ATTERRIR);
            assertFalse(drone.isEnVol());
            assertEquals(new Position3D(2, 2, 0), drone.getPosition());
        }
    }

    @Test
    public void testAtterrissageVerticalPasAPas() throws DeplacementException {
        Drone drone = drone(new VolAxeParAxe(), 1, 1);
        new DroneManager(drone).executer(DECOLLER, MONTER, ATTERRIR);
        assertEquals(Arrays.asList(new Position3D(1, 1, 0), new Position3D(1, 1, 1), new Position3D(1, 1, 2),
                new Position3D(1, 1, 1), new Position3D(1, 1, 0)), drone.getTrajet());
    }

    @Test
    public void testDoubleDecollageInterdit() throws DeplacementException {
        Drone drone = drone(new VolAxeParAxe(), 1, 1);
        DroneManager manager = new DroneManager(drone);
        manager.executer(DECOLLER);
        try {
            manager.executer(DECOLLER);
            fail("Un drone en vol ne peut pas redécoller");
        } catch (DeplacementException attendue) {
            assertEquals(new Position3D(1, 1, 1), drone.getPosition());
        }
    }

    @Test
    public void testCommandesDeVolRefuseesAuSol() {
        for (enumerations.ECommandeDrone commande : Arrays.asList(
                ATTERRIR, MONTER, DESCENDRE, AVANCER, DIAGONALE_GAUCHE, DIAGONALE_DROITE, STATIONNAIRE, RETOUR_BASE)) {
            Drone drone = drone(new VolAxeParAxe(), 1, 1);
            try {
                new DroneManager(drone).executer(commande);
                fail(commande + " doit être refusée au sol");
            } catch (DeplacementException attendue) {
                assertEquals(new Position3D(1, 1, 0), drone.getPosition());
                assertFalse(drone.isEnVol());
            }
        }
    }

    @Test
    public void testDescenteSousAltitudeMinimaleRefusee() throws DeplacementException {
        Drone drone = drone(new VolAxeParAxe(), 1, 1);
        DroneManager manager = new DroneManager(drone);
        manager.executer(DECOLLER);
        try {
            manager.executer(DESCENDRE);
            fail("Descendre au sol doit passer par ATTERRIR");
        } catch (DeplacementException attendue) {
            assertEquals(new Position3D(1, 1, 1), drone.getPosition());
            assertTrue(drone.isEnVol());
        }
    }

    @Test
    public void testMonteeAuDelaDuPlafondRefusee() throws DeplacementException {
        Drone drone = drone(new VolDiagonal(), 1, 1);
        DroneManager manager = new DroneManager(drone);
        manager.executer(DECOLLER, MONTER, MONTER);
        try {
            manager.executer(MONTER);
            fail("Le plafond du périmètre doit être respecté");
        } catch (DeplacementException attendue) {
            assertEquals(new Position3D(1, 1, 3), drone.getPosition());
        }
    }

    // ----- Déplacements horizontaux, diagonaux, rotations, stationnaire -----

    @Test
    public void testAvancerSelonChaqueOrientation() throws DeplacementException {
        Drone drone = drone(new VolAxeParAxe(), 2, 2);
        DroneManager manager = new DroneManager(drone);
        manager.executer(DECOLLER, AVANCER);
        assertEquals(new Position3D(2, 1, 1), drone.getPosition());
        manager.executer(PIVOTER_DROITE, AVANCER);
        assertEquals(new Position3D(3, 1, 1), drone.getPosition());
        manager.executer(PIVOTER_DROITE, AVANCER);
        assertEquals(new Position3D(3, 2, 1), drone.getPosition());
        manager.executer(PIVOTER_DROITE, AVANCER);
        assertEquals(new Position3D(2, 2, 1), drone.getPosition());
        assertEquals(WEST, drone.getSens());
    }

    @Test
    public void testDiagonales() throws DeplacementException {
        Drone drone = drone(new VolAxeParAxe(), 2, 2);
        DroneManager manager = new DroneManager(drone);
        manager.executer(DECOLLER, DIAGONALE_DROITE);
        assertEquals(new Position3D(3, 1, 1), drone.getPosition());
        manager.executer(DIAGONALE_GAUCHE);
        assertEquals(new Position3D(2, 0, 1), drone.getPosition());
        assertEquals(NORTH, drone.getSens());
    }

    @Test
    public void testRotationsSansChangementDePosition() throws DeplacementException {
        Drone drone = drone(new VolDiagonal(), 2, 2);
        DroneManager manager = new DroneManager(drone);
        manager.executer(PIVOTER_GAUCHE);
        assertEquals(WEST, drone.getSens());
        manager.executer(PIVOTER_GAUCHE, PIVOTER_GAUCHE, PIVOTER_DROITE);
        assertEquals(SOUTH, drone.getSens());
        assertEquals(new Position3D(2, 2, 0), drone.getPosition());
    }

    @Test
    public void testVolStationnaire() throws DeplacementException {
        Drone drone = drone(new VolAxeParAxe(), 2, 2);
        DroneManager manager = new DroneManager(drone);
        manager.executer(DECOLLER);
        int pas = drone.getTrajet().size();
        manager.executer(STATIONNAIRE, STATIONNAIRE);
        assertEquals(new Position3D(2, 2, 1), drone.getPosition());
        assertEquals(pas, drone.getTrajet().size());
        assertTrue(drone.isEnVol());
    }

    @Test
    public void testSortieHorizontaleRefuseeEtPositionConservee() throws DeplacementException {
        for (StrategieVol strategie : STRATEGIES) {
            Drone drone = drone(strategie, 0, 0);
            DroneManager manager = new DroneManager(drone);
            manager.executer(DECOLLER);
            for (enumerations.ECommandeDrone commande : Arrays.asList(AVANCER, DIAGONALE_GAUCHE, DIAGONALE_DROITE)) {
                try {
                    manager.executer(commande);
                    fail(commande + " doit sortir du périmètre");
                } catch (DeplacementException attendue) {
                    assertEquals(new Position3D(0, 0, 1), drone.getPosition());
                }
            }
        }
    }

    // ----- Pilotage par coordonnées -----

    @Test
    public void testAxeParAxeRegleAltitudePuisXPuisY() throws DeplacementException {
        Drone drone = drone(new VolAxeParAxe(), 0, 0);
        DroneManager manager = new DroneManager(drone);
        manager.executer(DECOLLER);
        manager.allerVers(2, 1, 2);
        assertEquals(Arrays.asList(new Position3D(0, 0, 0), new Position3D(0, 0, 1), new Position3D(0, 0, 2),
                new Position3D(1, 0, 2), new Position3D(2, 0, 2), new Position3D(2, 1, 2)), drone.getTrajet());
    }

    @Test
    public void testDiagonalAvanceSurTousLesAxes() throws DeplacementException {
        Drone drone = drone(new VolDiagonal(), 0, 0);
        DroneManager manager = new DroneManager(drone);
        manager.executer(DECOLLER);
        manager.allerVers(2, 1, 2);
        assertEquals(Arrays.asList(new Position3D(0, 0, 0), new Position3D(0, 0, 1),
                new Position3D(1, 1, 2), new Position3D(2, 1, 2)), drone.getTrajet());
    }

    @Test
    public void testLesDeuxStrategiesAtteignentLaCibleAvecUnNombreDePasDifferent() throws DeplacementException {
        Drone axe = drone(new VolAxeParAxe(), 0, 0);
        Drone diag = drone(new VolDiagonal(), 0, 0);
        for (Drone drone : new Drone[]{axe, diag}) {
            DroneManager manager = new DroneManager(drone);
            manager.executer(DECOLLER);
            manager.allerVers(5, 4, 3);
            assertEquals(new Position3D(5, 4, 3), drone.getPosition());
        }
        // Distance de Manhattan (5 + 4 + 2) contre distance de Tchebychev (5), plus départ et décollage.
        assertEquals(2 + 11, axe.getTrajet().size());
        assertEquals(2 + 5, diag.getTrajet().size());
    }

    @Test
    public void testAllerVersDescenteEtDirectionsNegatives() throws DeplacementException {
        for (StrategieVol strategie : STRATEGIES) {
            Drone drone = drone(strategie, 5, 5);
            DroneManager manager = new DroneManager(drone);
            manager.executer(DECOLLER, MONTER, MONTER);
            manager.allerVers(1, 2, 1);
            assertEquals(new Position3D(1, 2, 1), drone.getPosition());
        }
    }

    @Test
    public void testAllerVersPositionCouranteNeBougePas() throws DeplacementException {
        Drone drone = drone(new VolDiagonal(), 1, 1);
        DroneManager manager = new DroneManager(drone);
        manager.executer(DECOLLER);
        int pas = drone.getTrajet().size();
        manager.allerVers(1, 1, 1);
        assertEquals(pas, drone.getTrajet().size());
    }

    @Test
    public void testCiblesInvalidesRefuseesSansDeplacement() throws DeplacementException {
        int[][] cibles = {{6, 0, 1}, {0, 6, 1}, {0, 0, 4}, {-1, 0, 1}, {0, -1, 1}, {2, 2, 0}};
        for (StrategieVol strategie : STRATEGIES) {
            for (int[] c : cibles) {
                Drone drone = drone(strategie, 1, 1);
                DroneManager manager = new DroneManager(drone);
                manager.executer(DECOLLER);
                try {
                    manager.allerVers(c[0], c[1], c[2]);
                    fail("Cible invalide acceptée : " + Arrays.toString(c));
                } catch (DeplacementException attendue) {
                    assertEquals(new Position3D(1, 1, 1), drone.getPosition());
                    assertEquals(2, drone.getTrajet().size());
                }
            }
        }
    }

    @Test(expected = DeplacementException.class)
    public void testAllerVersAuSolRefuse() throws DeplacementException {
        new DroneManager(drone(new VolAxeParAxe(), 1, 1)).allerVers(2, 2, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCibleNullInterdite() throws DeplacementException {
        Drone drone = drone(new VolAxeParAxe(), 1, 1);
        drone.getStrategieVol().allerVers(drone, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCommandeNullInterdite() throws DeplacementException {
        Drone drone = drone(new VolAxeParAxe(), 1, 1);
        drone.getStrategieVol().executer(drone, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDroneNullInterdit() throws DeplacementException {
        new VolDiagonal().executer(null, DECOLLER);
    }

    // ----- Retour au point de départ -----

    @Test
    public void testRetourBaseEtAtterrissage() throws DeplacementException {
        for (StrategieVol strategie : STRATEGIES) {
            Drone drone = drone(strategie, 1, 4);
            DroneManager manager = new DroneManager(drone);
            manager.executer(DECOLLER);
            manager.allerVers(5, 0, 3);
            manager.executer(RETOUR_BASE);
            assertEquals(new Position3D(1, 4, 0), drone.getPosition());
            assertFalse(drone.isEnVol());
        }
    }

    @Test
    public void testRetourBaseRejointLaVerticaleAvantDeDescendre() throws DeplacementException {
        Drone drone = drone(new VolDiagonal(), 0, 0);
        DroneManager manager = new DroneManager(drone);
        manager.executer(DECOLLER, MONTER);
        manager.allerVers(2, 2, 2);
        manager.executer(RETOUR_BASE);
        int n = drone.getTrajet().size();
        // Les deux dernières positions sont à la verticale du départ.
        assertEquals(new Position3D(0, 0, 1), drone.getTrajet().get(n - 2));
        assertEquals(new Position3D(0, 0, 0), drone.getTrajet().get(n - 1));
        assertEquals(new Position3D(0, 0, 2), drone.getTrajet().get(n - 3));
    }

    @Test
    public void testChangementDeStrategiePendantLeVol() throws DeplacementException {
        Drone drone = drone(new VolAxeParAxe(), 0, 0);
        DroneManager manager = new DroneManager(drone);
        manager.executer(DECOLLER);
        manager.allerVers(1, 1, 1);
        assertEquals(new Position3D(1, 0, 1), drone.getTrajet().get(2));
        drone.setStrategieVol(new VolDiagonal());
        manager.allerVers(2, 2, 1);
        assertEquals(new Position3D(2, 2, 1), drone.getTrajet().get(4));
        assertEquals(5, drone.getTrajet().size());
    }
}
