# P4P — Puissance Quatre Plus

[![Compilation et tests](https://github.com/Majinzizou/L1-Info2B-P4P/actions/workflows/ci.yml/badge.svg)](https://github.com/Majinzizou/L1-Info2B-P4P/actions/workflows/ci.yml)

Jeu de plateau à deux joueurs en **Java Swing**, réalisé pour le projet d'**Info2B**
(Licence Informatique-Électronique 1re année, Université de Bourgogne, 2024-2025), en binôme.

<p align="center">
  <img src="docs/captures/partie.png" width="640" alt="Partie en cours entre Mario et Sonic">
</p>

## Le jeu

C'est un mélange de Puissance 4 et de jeu de semailles, sur un plateau de **4 × 4** cases.

- Au départ, chaque coin contient une pile de **2 galets neutres** (orange).
- Chaque joueur possède **8 galets** à sa couleur : **rouge** pour le joueur 1, **marron** pour le joueur 2.
- La couleur d'une case est celle du galet **au sommet** de sa pile (jaune = case vide).

### Déroulement d'un tour

1. Le joueur clique sur une case **non vide** : il y pose un de ses galets, puis ramasse toute la pile.
2. Il **sème** ensuite les galets un par un, en commençant par celui du bas de la pile :
   chaque galet va sur une case **voisine** (haut, bas, gauche ou droite) de la précédente,
   **sans revenir** sur la case d'où il vient.
3. Quand il n'a plus de galet en main, c'est au tour de l'adversaire.

<p align="center">
  <img src="docs/captures/partie.gif" width="560" alt="Animation : quelques tours joués en cliquant sur les cases">
</p>

Les galets encore en main sont affichés à droite (« Galets à déposer ») :

<p align="center">
  <img src="docs/captures/semis.png" width="560" alt="Semis en cours : deux galets restent à déposer">
</p>

### Fin de partie

- **Victoire** : à la fin de son tour, le joueur a 4 sommets de sa couleur alignés
  (ligne, colonne ou diagonale).
- **Match nul** : un joueur doit jouer alors qu'il n'a plus de galet.

## Fonctionnalités

- choix des deux joueurs parmi une liste, avec pseudo et photo ;
- création de joueurs (pseudo unique, photo choisie sur le disque) et fiche de chaque joueur ;
- historique des parties : chaque victoire ou match nul est enregistré chez les deux joueurs ;
- **classement** avec histogramme des victoires, et **scores** en camembert
  (un clic sur un joueur affiche ses statistiques).

<p align="center">
  <img src="docs/captures/scores.png" width="420" alt="Scores en camembert">
  &nbsp;
  <img src="docs/captures/classement.png" width="380" alt="Classement avec histogramme">
</p>

Menus : **Jeu** (Rejouer, Quitter), **Joueurs** (Sélectionner, Ajouter, Visualiser),
**Statistiques** (Classement, Scores).

## Lancer le projet

**Sans rien compiler** : télécharger `P4P.jar` dans les [Releases](https://github.com/Majinzizou/L1-Info2B-P4P/releases/latest),
puis double-cliquer dessus ou lancer `java -jar P4P.jar` (Java 17 ou plus récent).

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

## Tests

`test/P4PTest.java` contient des tests **JUnit 5** : les règles du jeu, l'enregistrement des
parties chez les deux joueurs, et de vraies parties jouées en cliquant dans l'interface.
Ils tournent sur GitHub à chaque push (l'interface sous Xvfb, un écran virtuel).

## Organisation du code

| Classe | Rôle |
| --- | --- |
| `P4P` | fenêtre principale : affichage du plateau, déroulement d'un tour, menus |
| `Jeu` | règles : cases voisines, interdiction du retour arrière, détection de la victoire |
| `Plateau`, `Case` | grille 4 × 4 de piles de galets (sommet, empiler, défiler) |
| `Joueur`, `LesJoueurs` | pseudo, photo, niveau, historique des résultats contre chaque adversaire |
| `Partie`, `LesParties` | parties jouées ; créer une `Partie` enregistre le résultat chez les deux joueurs |
| `SelectionJoueurDlg`, `SaisieJoueurDlg`, `VisuJoueurDlg` | choix, création et fiche des joueurs |
| `ClassementDlg`, `ScoresDlg` | classement (histogramme) et scores (camembert) |

```
src/          code source (.java + .form des fenêtres NetBeans)
src/Img/      photos des joueurs
test/         tests JUnit 5
docs/         captures d'écran
nbproject/    configuration NetBeans / Ant
```
