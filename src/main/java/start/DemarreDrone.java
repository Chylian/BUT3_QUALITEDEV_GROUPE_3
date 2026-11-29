package start;

import exceptions.DeplacementException;
import modele.Drone;
import modele.Perimetre;
import service.DroneManager;
import strategie.VolAxeParAxe;
import strategie.VolDiagonal;

import static enumerations.ECommandeDrone.*;
import static enumerations.EDirection.NORTH;

/** Démonstration du drone avec deux stratégies de vol. */
public class DemarreDrone {
    public static void main(String[] args) throws DeplacementException {
        Drone drone = new Drone(new Perimetre(10, 10, 5), 1, 1, NORTH, new VolAxeParAxe());
        DroneManager manager = new DroneManager(drone);

        manager.executer(DECOLLER, MONTER, PIVOTER_DROITE, AVANCER, DIAGONALE_DROITE, STATIONNAIRE);
        System.out.println("Après les commandes : " + drone);

        manager.allerVers(6, 4, 3);
        System.out.println("Axe par axe vers (6, 4, 3) : " + drone);

        drone.setStrategieVol(new VolDiagonal());
        manager.allerVers(9, 9, 5);
        System.out.println("En diagonale vers (9, 9, 5) : " + drone);

        manager.executer(RETOUR_BASE);
        System.out.println("Après le retour à la base : " + drone);
    }
}
