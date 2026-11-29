package modele;

import enumerations.EDirection;
import interfaces.IRobotVolant;
import strategie.StrategieVol;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Drone : robot volant dont la stratégie de vol est interchangeable. */
public class Drone implements IRobotVolant {

    private final Perimetre perimetre;
    private final Position3D positionDepart;
    private final List<Position3D> trajet = new ArrayList<>();
    private Position3D position;
    private EDirection sens;
    private boolean enVol;
    private StrategieVol strategieVol;

    /** Le drone démarre au sol (Z = 0), à l'intérieur du périmètre. */
    public Drone(Perimetre perimetre, int posX, int posY, EDirection sens, StrategieVol strategieVol) {
        if (perimetre == null) {
            throw new IllegalArgumentException("Le périmètre est obligatoire");
        }
        Position3D depart = new Position3D(posX, posY, 0);
        if (!perimetre.contient(depart)) {
            throw new IllegalArgumentException("Position de départ hors du périmètre : " + depart);
        }
        this.perimetre = perimetre;
        this.positionDepart = depart;
        setSens(sens);
        setStrategieVol(strategieVol);
        setPosition(depart);
    }

    @Override
    public Position3D getPosition() {
        return position;
    }

    /** Toute nouvelle position est vérifiée puis ajoutée au trajet. */
    @Override
    public void setPosition(Position3D position) {
        if (!perimetre.contient(position)) {
            throw new IllegalArgumentException("Position hors du périmètre : " + position);
        }
        this.position = position;
        trajet.add(position);
    }

    @Override
    public Position3D getPositionDepart() {
        return positionDepart;
    }

    @Override
    public EDirection getSens() {
        return sens;
    }

    @Override
    public void setSens(EDirection sens) {
        if (sens == null) {
            throw new IllegalArgumentException("L'orientation ne peut pas être null");
        }
        this.sens = sens;
    }

    @Override
    public boolean isEnVol() {
        return enVol;
    }

    @Override
    public void setEnVol(boolean enVol) {
        this.enVol = enVol;
    }

    @Override
    public Perimetre getPerimetre() {
        return perimetre;
    }

    @Override
    public StrategieVol getStrategieVol() {
        return strategieVol;
    }

    /** Changement de stratégie possible pendant l'exécution. */
    public void setStrategieVol(StrategieVol strategieVol) {
        if (strategieVol == null) {
            throw new IllegalArgumentException("La stratégie de vol ne peut pas être null");
        }
        this.strategieVol = strategieVol;
    }

    /** @return les positions successives occupées, départ compris (lecture seule). */
    public List<Position3D> getTrajet() {
        return Collections.unmodifiableList(trajet);
    }

    @Override
    public String toString() {
        return "Drone en " + position + ", orienté " + sens + (enVol ? ", en vol" : ", au sol");
    }
}
