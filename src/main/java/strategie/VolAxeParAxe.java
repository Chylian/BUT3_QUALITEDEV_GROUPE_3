package strategie;

import modele.Position3D;

/**
 * Vol prudent : déplacements uniquement verticaux puis horizontaux.
 * Le drone règle d'abord son altitude (Z), puis X, puis Y.
 */
public class VolAxeParAxe extends StrategieVolAbstraite {

    @Override
    protected Position3D prochainPas(Position3D courante, Position3D cible) {
        if (courante.getZ() != cible.getZ()) {
            return courante.decaler(0, 0, Integer.signum(cible.getZ() - courante.getZ()));
        }
        if (courante.getX() != cible.getX()) {
            return courante.decaler(Integer.signum(cible.getX() - courante.getX()), 0, 0);
        }
        return courante.decaler(0, Integer.signum(cible.getY() - courante.getY()), 0);
    }
}
