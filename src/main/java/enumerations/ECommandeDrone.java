package enumerations;

/** Instructions élémentaires comprises par un drone. */
public enum ECommandeDrone {
    /** Quitter le sol (altitude 0 vers 1). */
    DECOLLER,
    /** Revenir au sol à la verticale de la position courante. */
    ATTERRIR,
    /** Monter d'un niveau sur l'axe Z. */
    MONTER,
    /** Descendre d'un niveau sur l'axe Z (sans toucher le sol : utiliser ATTERRIR). */
    DESCENDRE,
    /** Avancer d'une case dans le sens courant. */
    AVANCER,
    /** Avancer en diagonale vers l'avant gauche. */
    DIAGONALE_GAUCHE,
    /** Avancer en diagonale vers l'avant droit. */
    DIAGONALE_DROITE,
    /** Pivoter de 90° vers la gauche. */
    PIVOTER_GAUCHE,
    /** Pivoter de 90° vers la droite. */
    PIVOTER_DROITE,
    /** Rester immobile en vol. */
    STATIONNAIRE,
    /** Rejoindre la verticale du point de départ puis atterrir. */
    RETOUR_BASE
}
