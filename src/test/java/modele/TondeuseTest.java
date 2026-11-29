package modele;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import enumerations.EDeplacement;
import enumerations.EDirection;
import exceptions.DeplacementException;
import service.RobotManager;

public class TondeuseTest {

    private Tondeuse tondeuse;

    @Test
    public void testAvancerNord() throws DeplacementException {
        tondeuse = new Tondeuse(10, 10, 5, 5, EDirection.NORTH);

        new RobotManager(tondeuse).deplacement(EDeplacement.A);

        assertEquals(5, tondeuse.getCaseFinale().getX());
        assertEquals(4, tondeuse.getCaseFinale().getY()); // convention du TP : le Nord diminue Y
    }

    @Test
    public void testAvancerEst() throws DeplacementException {
        tondeuse = new Tondeuse(10, 10, 5, 5, EDirection.EAST);

        new RobotManager(tondeuse).deplacement(EDeplacement.A);

        assertEquals(6, tondeuse.getCaseFinale().getX());
        assertEquals(5, tondeuse.getCaseFinale().getY());
    }

    @Test
    public void testAvancerSud() throws DeplacementException {
        tondeuse = new Tondeuse(10, 10, 5, 5, EDirection.SOUTH);

        new RobotManager(tondeuse).deplacement(EDeplacement.A);

        assertEquals(5, tondeuse.getCaseFinale().getX());
        assertEquals(6, tondeuse.getCaseFinale().getY()); // convention du TP : le Sud augmente Y
    }

    @Test
    public void testAvancerOuest() throws DeplacementException {
        tondeuse = new Tondeuse(10, 10, 5, 5, EDirection.WEST);

        new RobotManager(tondeuse).deplacement(EDeplacement.A);

        assertEquals(4, tondeuse.getCaseFinale().getX());
        assertEquals(5, tondeuse.getCaseFinale().getY());
    }

    @Test(expected = DeplacementException.class)
    public void testAvancerHorsLimitesThrowsException() throws DeplacementException {
        // En (0,0) face à l'Ouest : X devient -1
        tondeuse = new Tondeuse(5, 5, 0, 0, EDirection.WEST);

        new RobotManager(tondeuse).deplacement(EDeplacement.A);
    }
}