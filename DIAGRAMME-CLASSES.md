# Diagramme de classes — Projet Robot (Sprint 1)

## 1. Robots au sol : tondeuse, aspirateur et pattern Strategy

```mermaid
classDiagram
    direction LR

    class IRobot {
        <<interface>>
        +getSens() EDirection
        +setSens(EDirection) void
        +getCaseFinale() Case
        +setCaseFinale(Case) void
        +getGrille() Grille
        +getStrategieDeplacement() StrategieDeplacement
    }

    class Tondeuse {
        -pelouse Grille
        -caseDepart Case
        -caseFinale Case
        -sens EDirection
        -modeDeplacement EModeDeplacement
        -strategieDeplacement StrategieDeplacement
        +setModeDeplacement(EModeDeplacement) void
    }

    class Aspirateur

    class RobotManager {
        -robot IRobot
        +deplacement(EDeplacement) void
    }

    class StrategieDeplacement {
        <<interface>>
        +deplacer(IRobot, EDeplacement) void
    }

    class DeplacementStandard {
        #nombreCasesParAvance() int
        +deplacer(IRobot, EDeplacement) void
    }

    class DeplacementRapide {
        #nombreCasesParAvance() int
    }

    class Grille {
        -cases List~Case~
        +getTaille() int
        +getCase(int, int) Case
    }

    class Case {
        -x int
        -y int
        +getX() int
        +getY() int
    }

    class EDeplacement {
        <<enumeration>>
        A
        G
        D
    }

    class EDirection {
        <<enumeration>>
        NORTH
        EAST
        SOUTH
        WEST
        +getDx() int
        +getDy() int
        +gauche() EDirection
        +droite() EDirection
    }

    class EModeDeplacement {
        <<enumeration>>
        STANDARD
        RAPIDE
    }

    class DeplacementException {
        +DeplacementException(String)
    }

    Tondeuse ..|> IRobot
    Aspirateur ..|> IRobot
    DeplacementStandard ..|> StrategieDeplacement
    DeplacementRapide --|> DeplacementStandard
    RobotManager --> IRobot : pilote
    IRobot --> StrategieDeplacement : possède une stratégie
    StrategieDeplacement ..> DeplacementException : lève
    Tondeuse --> Grille
    Tondeuse --> EModeDeplacement
    Grille "1" *-- "many" Case
    IRobot ..> EDirection
    StrategieDeplacement ..> EDeplacement
```

Le `RobotManager` (contexte) ne connaît pas la logique de déplacement : il appelle la stratégie du robot. `DeplacementRapide` redéfinit seulement la distance d'une avance (deux cases).

## 2. Drone en 3D et stratégies de vol

```mermaid
classDiagram
    direction LR

    class IRobotVolant {
        <<interface>>
        +getPosition() Position3D
        +setPosition(Position3D) void
        +getPositionDepart() Position3D
        +getSens() EDirection
        +setSens(EDirection) void
        +isEnVol() boolean
        +setEnVol(boolean) void
        +getPerimetre() Perimetre
        +getStrategieVol() StrategieVol
    }

    class Drone {
        -position Position3D
        -positionDepart Position3D
        -sens EDirection
        -enVol boolean
        -trajet List~Position3D~
        +setStrategieVol(StrategieVol) void
        +getTrajet() List~Position3D~
    }

    class DroneManager {
        -drone IRobotVolant
        +executer(ECommandeDrone) void
        +allerVers(int, int, int) void
    }

    class StrategieVol {
        <<interface>>
        +executer(IRobotVolant, ECommandeDrone) void
        +allerVers(IRobotVolant, Position3D) void
    }

    class StrategieVolAbstraite {
        <<abstract>>
        #prochainPas(Position3D, Position3D) Position3D
    }

    class VolAxeParAxe {
        #prochainPas(Position3D, Position3D) Position3D
    }

    class VolDiagonal {
        #prochainPas(Position3D, Position3D) Position3D
    }

    class Perimetre {
        -xMax int
        -yMax int
        -zMax int
        +contient(Position3D) boolean
    }

    class Position3D {
        -x int
        -y int
        -z int
        +decaler(int, int, int) Position3D
        +estAuSol() boolean
    }

    class ECommandeDrone {
        <<enumeration>>
        DECOLLER
        ATTERRIR
        MONTER
        DESCENDRE
        AVANCER
        DIAGONALE_GAUCHE
        DIAGONALE_DROITE
        PIVOTER_GAUCHE
        PIVOTER_DROITE
        STATIONNAIRE
        RETOUR_BASE
    }

    Drone ..|> IRobotVolant
    DroneManager --> IRobotVolant : pilote
    IRobotVolant --> StrategieVol : possède une stratégie
    StrategieVolAbstraite ..|> StrategieVol
    VolAxeParAxe --|> StrategieVolAbstraite
    VolDiagonal --|> StrategieVolAbstraite
    Drone --> Perimetre
    Drone --> Position3D
    StrategieVol ..> ECommandeDrone
```

Le `DroneManager` joue le même rôle que le `RobotManager` : il délègue à la `StrategieVol` du drone. La stratégie se change en plein vol avec `setStrategieVol`. Pour ajouter une nouvelle façon de voler, il suffit de créer une sous-classe de `StrategieVolAbstraite` qui redéfinit `prochainPas`.
