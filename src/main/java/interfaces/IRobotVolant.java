package interfaces;

import enumerations.EDirection;
import modele.Perimetre;
import modele.Position3D;
import strategie.StrategieVol;

/**
 * Contrat d'un robot évoluant en trois dimensions.
 * Séparé de IRobot (principe de ségrégation des interfaces) : un drone n'a ni Case ni Grille.
 */
public interface IRobotVolant {
    Position3D getPosition();
    void setPosition(Position3D position);
    Position3D getPositionDepart();
    EDirection getSens();
    void setSens(EDirection sens);
    boolean isEnVol();
    void setEnVol(boolean enVol);
    Perimetre getPerimetre();
    StrategieVol getStrategieVol();
}
