# Sprint 1 — Intégration du drone

## Architecture

```text
RobotManager  ---> IRobot        <--- Tondeuse, Aspirateur      (2D, inchangé)
                     |
                     v
              StrategieDeplacement <--- DeplacementStandard <--- DeplacementRapide

DroneManager  ---> IRobotVolant  <--- Drone                     (3D, nouveau)
                     |               |-- Perimetre (0..xMax, 0..yMax, 0..zMax)
                     v               |-- Position3D (x, y, z), z = 0 : au sol
                 StrategieVol (interface)
                     ^
                     |
           StrategieVolAbstraite        commandes communes
               ^              ^
               |              |
         VolAxeParAxe     VolDiagonal   prochainPas() : calcul du trajet
```

- **Strategy** : `DroneManager` (le contexte) ne connaît pas la logique de vol, il délègue à la `StrategieVol` du drone. La stratégie se change pendant l'exécution (`setStrategieVol`).
- **Open/Closed** : une nouvelle façon de voler = une nouvelle sous-classe de `StrategieVolAbstraite` qui redéfinit `prochainPas()`, sans modifier le reste.
- **Ségrégation des interfaces** : le drone a sa propre interface `IRobotVolant`. `IRobot` (Case, Grille 2D) n'est pas modifiée, la tondeuse n'est donc pas impactée.
- **Inversion des dépendances** : stratégies et manager dépendent de `IRobotVolant`, pas de la classe `Drone`.

## Commandes du drone (`ECommandeDrone`)

| Commande | Effet | Condition |
|---|---|---|
| `DECOLLER` | Z : 0 vers 1 | au sol |
| `ATTERRIR` | descend verticalement jusqu'à Z = 0 | en vol |
| `MONTER` / `DESCENDRE` | Z ± 1 (pas en dessous de 1 : utiliser `ATTERRIR`) | en vol |
| `AVANCER` | une case dans le sens courant | en vol |
| `DIAGONALE_GAUCHE` / `DIAGONALE_DROITE` | une case en diagonale avant gauche / droite | en vol |
| `PIVOTER_GAUCHE` / `PIVOTER_DROITE` | rotation de 90°, position inchangée | toujours |
| `STATIONNAIRE` | reste en place | en vol |
| `RETOUR_BASE` | rejoint la verticale du départ puis atterrit | en vol |

Pilotage par coordonnées : `DroneManager.allerVers(x, y, z)`. La cible doit être dans le périmètre et en vol (Z >= 1). Sinon, `DeplacementException` est levée et la position est conservée.

- `VolAxeParAxe` : règle d'abord l'altitude, puis X, puis Y (déplacements verticaux et horizontaux).
- `VolDiagonal` : se rapproche sur tous les axes à chaque pas (déplacements diagonaux, moins de pas).

Conventions conservées : le Nord diminue Y, le Sud augmente Y, l'Est augmente X, l'Ouest diminue X.

## Exécuter

- `mvn verify` : compilation, tests et rapport de couverture dans `target/site/jacoco/index.html`.
- Démonstration : `start.DemarreDrone` (drone) et `start.DemarreTondeuse` (tondeuse, inchangée).

## Intégration continue

`.github/workflows/maven-publish.yml` lance `mvn verify` à chaque push et pull request. Le job échoue si la compilation ou un test échoue. Le résumé du job indique le nombre de tests et le taux de couverture, et le rapport JaCoCo est téléchargeable dans les artefacts.

## Bilan tests et couverture

| | Avant le sprint | Après le sprint |
|---|---|---|
| Nombre de tests | 7 | 62 |
| Couverture des instructions | à relever dans la CI | à relever dans la CI |
| Couverture des branches | à relever dans la CI | à relever dans la CI |
