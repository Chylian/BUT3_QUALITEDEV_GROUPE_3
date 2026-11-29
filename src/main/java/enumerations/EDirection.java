package enumerations;

public enum EDirection {

	NORTH("N"), EAST("E"), WEST("W"), SOUTH("S");

	private final String code;

	protected String getCode() {
		return code;
	}

	EDirection(String code) {
		this.code = code;
	}

	/** Décalage sur X d'une case vers l'avant (convention du TP : l'Est augmente X). */
	public int getDx() {
		switch (this) {
			case EAST: return 1;
			case WEST: return -1;
			default: return 0;
		}
	}

	/** Décalage sur Y d'une case vers l'avant (convention du TP : le Nord diminue Y). */
	public int getDy() {
		switch (this) {
			case NORTH: return -1;
			case SOUTH: return 1;
			default: return 0;
		}
	}

	/** @return l'orientation obtenue après un quart de tour à gauche. */
	public EDirection gauche() {
		switch (this) {
			case NORTH: return WEST;
			case WEST: return SOUTH;
			case SOUTH: return EAST;
			default: return NORTH;
		}
	}

	/** @return l'orientation obtenue après un quart de tour à droite. */
	public EDirection droite() {
		switch (this) {
			case NORTH: return EAST;
			case EAST: return SOUTH;
			case SOUTH: return WEST;
			default: return NORTH;
		}
	}
}
