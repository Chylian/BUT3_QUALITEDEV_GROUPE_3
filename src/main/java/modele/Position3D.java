package modele;

/** Position immuable dans l'espace (X, Y, Z). Z représente l'altitude, 0 = sol. */
public final class Position3D {

    private final int x;
    private final int y;
    private final int z;

    public Position3D(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getZ() {
        return z;
    }

    /** @return une nouvelle position décalée de (dx, dy, dz). */
    public Position3D decaler(int dx, int dy, int dz) {
        return new Position3D(x + dx, y + dy, z + dz);
    }

    public boolean estAuSol() {
        return z == 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Position3D)) {
            return false;
        }
        Position3D autre = (Position3D) o;
        return x == autre.x && y == autre.y && z == autre.z;
    }

    @Override
    public int hashCode() {
        return 31 * (31 * x + y) + z;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ", " + z + ")";
    }
}
