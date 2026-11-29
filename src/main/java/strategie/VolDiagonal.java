package strategie;

import modele.Position3D;

/**
 * Vol direct : à chaque pas, le drone se rapproche de la cible sur tous les axes à la fois
 * (déplacement en diagonale), ce qui réduit le nombre de pas.
 */
public class VolDiagonal extends StrategieVolAbstraite {

    @Override
    protected Position3D prochainPas(Position3D courante, Position3D cible) {
        return courante.decaler(
                Integer.signum(cible.getX() - courante.getX()),
                Integer.signum(cible.getY() - courante.getY()),
                Integer.signum(cible.getZ() - courante.getZ()));
    }
}
