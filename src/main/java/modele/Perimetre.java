package modele;

/**
 * Périmètre de vol autorisé : coordonnées comprises entre (0, 0, 0) et (xMax, yMax, zMax),
 * limites incluses, comme pour la grille de la tondeuse.
 */
public class Perimetre {

    private final int xMax;
    private final int yMax;
    private final int zMax;

    public Perimetre(int xMax, int yMax, int zMax) {
        if (xMax < 0 || yMax < 0 || zMax < 1) {
            throw new IllegalArgumentException(
                    "Périmètre invalide : X et Y doivent être >= 0 et Z >= 1 pour pouvoir voler");
        }
        this.xMax = xMax;
        this.yMax = yMax;
        this.zMax = zMax;
    }

    public boolean contient(Position3D position) {
        return position != null
                && position.getX() >= 0 && position.getX() <= xMax
                && position.getY() >= 0 && position.getY() <= yMax
                && position.getZ() >= 0 && position.getZ() <= zMax;
    }

    public int getXMax() {
        return xMax;
    }

    public int getYMax() {
        return yMax;
    }

    public int getZMax() {
        return zMax;
    }
}
