# P4P — Puissance Quatre Plus

Jeu de plateau à deux joueurs en **Java Swing**, réalisé pour le projet d'**Info2B**
(Licence Informatique-Électronique 1re année, Université de Bourgogne, 2024-2025), en binôme.

## Le jeu

Variante du Puissance 4 sur un plateau 4×4 : chaque joueur dispose de 8 pions,
les pions s'empilent sur les cases et peuvent être déplacés vers une case adjacente
(sans retour arrière). Le premier qui aligne 4 sommets de sa couleur (ligne, colonne
ou diagonale) gagne.

Fonctionnalités :

- choix des deux joueurs parmi une liste (pseudo + photo) ;
- création et consultation des fiches joueurs ;
- historique des parties et classement ;
- statistiques des victoires sous forme de camembert (`ScoresDlg`).

## Lancer le projet

**NetBeans** : ouvrir le dossier comme projet puis *Run*.

**Ant** (Java 17) :

```bash
ant run
```

**Sans IDE** :

```bash
javac -d build/classes src/*.java
cp -r src/Img build/classes/
java -cp build/classes P4P
```

## Organisation

```
src/          code source (classes métier + fenêtres Swing .java/.form)
src/Img/      photos des joueurs
docs/         rapport du projet (Rapport_Info2B.pdf)
nbproject/    configuration NetBeans / Ant
```
