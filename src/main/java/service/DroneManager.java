package service;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import interfaces.IRobotVolant;
import modele.Position3D;

/** Contexte du pattern Strategy pour les robots volants : délègue à la stratégie du drone. */
public class DroneManager {

    private final IRobotVolant drone;

    public DroneManager(IRobotVolant drone) {
        if (drone == null) {
            throw new IllegalArgumentException("Un drone est obligatoire");
        }
        this.drone = drone;
    }

    public void executer(ECommandeDrone commande) throws DeplacementException {
        drone.getStrategieVol().executer(drone, commande);
    }

    /** Exécute une suite de commandes ; s'arrête à la première commande impossible. */
    public void executer(ECommandeDrone... commandes) throws DeplacementException {
        for (ECommandeDrone commande : commandes) {
            executer(commande);
        }
    }

    /** Pilotage par coordonnées. */
    public void allerVers(int x, int y, int z) throws DeplacementException {
        drone.getStrategieVol().allerVers(drone, new Position3D(x, y, z));
    }
}
