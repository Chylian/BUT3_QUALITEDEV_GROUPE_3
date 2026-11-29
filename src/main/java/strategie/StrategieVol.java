package strategie;

import enumerations.ECommandeDrone;
import exceptions.DeplacementException;
import interfaces.IRobotVolant;
import modele.Position3D;

/** Contrat Strategy des robots volants. */
public interface StrategieVol {

    /** Exécute une instruction élémentaire (décollage, rotation, avance...). */
    void executer(IRobotVolant drone, ECommandeDrone commande) throws DeplacementException;

    /** Pilotage par coordonnées : rejoint la position cible, en vol. */
    void allerVers(IRobotVolant drone, Position3D cible) throws DeplacementException;
}
