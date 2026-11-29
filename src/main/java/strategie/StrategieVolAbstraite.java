package strategie;

import enumerations.ECommandeDrone;
import enumerations.EDirection;
import exceptions.DeplacementException;
import interfaces.IRobotVolant;
import modele.Position3D;

/**
 * Comportement commun à toutes les stratégies de vol.
 * Seul le calcul du trajet vers une cible change d'une stratégie à l'autre
 * (méthode {@link #prochainPas}).
 */
public abstract class StrategieVolAbstraite implements StrategieVol {

    @Override
    public void executer(IRobotVolant drone, ECommandeDrone commande) throws DeplacementException {
        if (drone == null || commande == null) {
            throw new IllegalArgumentException("Le drone et la commande sont obligatoires");
        }
        EDirection sens = drone.getSens();
        switch (commande) {
            case DECOLLER:
                decoller(drone);
                break;
            case ATTERRIR:
                atterrir(drone);
                break;
            case MONTER:
                verifierEnVol(drone);
                deplacer(drone, 0, 0, 1);
                break;
            case DESCENDRE:
                verifierEnVol(drone);
                if (drone.getPosition().getZ() <= 1) {
                    throw new DeplacementException("Altitude minimale de vol atteinte : utiliser ATTERRIR");
                }
                deplacer(drone, 0, 0, -1);
                break;
            case AVANCER:
                verifierEnVol(drone);
                deplacer(drone, sens.getDx(), sens.getDy(), 0);
                break;
            case DIAGONALE_GAUCHE:
                verifierEnVol(drone);
                deplacer(drone, sens.getDx() + sens.gauche().getDx(), sens.getDy() + sens.gauche().getDy(), 0);
                break;
            case DIAGONALE_DROITE:
                verifierEnVol(drone);
                deplacer(drone, sens.getDx() + sens.droite().getDx(), sens.getDy() + sens.droite().getDy(), 0);
                break;
            case PIVOTER_GAUCHE:
                drone.setSens(sens.gauche());
                break;
            case PIVOTER_DROITE:
                drone.setSens(sens.droite());
                break;
            case STATIONNAIRE:
                // Le drone reste à sa position : seule la condition de vol est vérifiée.
                verifierEnVol(drone);
                break;
            case RETOUR_BASE:
                retourBase(drone);
                break;
            default:
                throw new IllegalArgumentException("Commande inconnue : " + commande);
        }
    }

    @Override
    public void allerVers(IRobotVolant drone, Position3D cible) throws DeplacementException {
        if (drone == null || cible == null) {
            throw new IllegalArgumentException("Le drone et la cible sont obligatoires");
        }
        verifierEnVol(drone);
        if (!drone.getPerimetre().contient(cible)) {
            throw new DeplacementException("Cible hors du périmètre autorisé : " + cible);
        }
        if (cible.estAuSol()) {
            throw new DeplacementException("La cible doit être en vol (Z >= 1) : utiliser ATTERRIR");
        }
        // La cible et la position courante sont dans le périmètre (un pavé) :
        // chaque pas intermédiaire y reste donc aussi.
        while (!drone.getPosition().equals(cible)) {
            drone.setPosition(prochainPas(drone.getPosition(), cible));
        }
    }

    /**
     * Point d'extension du pattern : calcule la position suivante sur le trajet.
     * Chaque pas doit rapprocher le drone de la cible.
     */
    protected abstract Position3D prochainPas(Position3D courante, Position3D cible);

    private void decoller(IRobotVolant drone) throws DeplacementException {
        if (drone.isEnVol()) {
            throw new DeplacementException("Le drone est déjà en vol");
        }
        deplacer(drone, 0, 0, 1);
        drone.setEnVol(true);
    }

    private void atterrir(IRobotVolant drone) throws DeplacementException {
        verifierEnVol(drone);
        while (!drone.getPosition().estAuSol()) {
            drone.setPosition(drone.getPosition().decaler(0, 0, -1));
        }
        drone.setEnVol(false);
    }

    private void retourBase(IRobotVolant drone) throws DeplacementException {
        verifierEnVol(drone);
        Position3D depart = drone.getPositionDepart();
        allerVers(drone, new Position3D(depart.getX(), depart.getY(), drone.getPosition().getZ()));
        atterrir(drone);
    }

    private void verifierEnVol(IRobotVolant drone) throws DeplacementException {
        if (!drone.isEnVol()) {
            throw new DeplacementException("Le drone doit d'abord décoller");
        }
    }

    /** Déplacement élémentaire : refusé, sans changer la position, s'il sort du périmètre. */
    private void deplacer(IRobotVolant drone, int dx, int dy, int dz) throws DeplacementException {
        Position3D cible = drone.getPosition().decaler(dx, dy, dz);
        if (!drone.getPerimetre().contient(cible)) {
            throw new DeplacementException("Déplacement impossible : " + cible + " est hors du périmètre");
        }
        drone.setPosition(cible);
    }
}
