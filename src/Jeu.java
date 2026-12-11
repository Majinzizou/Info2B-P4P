public class Jeu {
    private Plateau platJeu;  

    public Jeu() {
        this.platJeu = new Plateau();
        this.platJeu.initPlateauJeu();  
        this.platJeu.afficheValPlateau(); 
    }


    public Plateau getPlateau() {
        return this.platJeu;
    }

    public boolean gagne(int valj) {
        // Vérifie les lignes, colonnes et diagonales
        for (int i = 0; i < 4; i++) {
            // Vérification des lignes
            if (this.platJeu.getSommetCase(i, 0) == valj &&
                this.platJeu.getSommetCase(i, 1) == valj &&
                this.platJeu.getSommetCase(i, 2) == valj &&
                this.platJeu.getSommetCase(i, 3) == valj) {
                return true;
            }
            // Vérification des colonnes
            if (this.platJeu.getSommetCase(0, i) == valj &&
                this.platJeu.getSommetCase(1, i) == valj &&
                this.platJeu.getSommetCase(2, i) == valj &&
                this.platJeu.getSommetCase(3, i) == valj) {
                return true;
            }
        }

        // Vérification des diagonales
        if (this.platJeu.getSommetCase(0, 0) == valj &&
            this.platJeu.getSommetCase(1, 1) == valj &&
            this.platJeu.getSommetCase(2, 2) == valj &&
            this.platJeu.getSommetCase(3, 3) == valj) {
            return true;
        }
        if (this.platJeu.getSommetCase(0, 3) == valj &&
            this.platJeu.getSommetCase(1, 2) == valj &&
            this.platJeu.getSommetCase(2, 1) == valj &&
            this.platJeu.getSommetCase(3, 0) == valj) {
            return true;
        }

        return false;
    }


    public boolean adjacent(int xd, int yd, int xa, int ya) {
        // Les cases sont adjacentes si elles partagent une même ligne ou une même colonne
        if ((Math.abs(xd - xa) == 1 && yd == ya) || (Math.abs(yd - ya) == 1 && xd == xa)) {
            return true;
        }
        return false;
    }

    public int jouePion(int pxd, int pyd, int xd, int yd, int xa, int ya, int valp) {
        // Vérifie si les cases sont identiques (pas de retour en arrière)
        if (xa == pxd && ya == pyd) {
            System.out.println("Mouvement interdit : pas de retour arrière");
            return 1;
        }

        // Vérifie si les positions sont adjacentes
        if (!adjacent(xd, yd, xa, ya)) {
            System.out.println("Mouvement interdit : positions non adjacentes");
            return 2;
        }

        // Si les positions sont valides, dépose le pion sur la case (xa, ya)
        this.platJeu.deposePion(valp, xa, ya);
        return 0; 
    }






   
   public boolean finPartie() {
    
    if (gagne(1)) {
        System.out.println("Le joueur 1 a gagné !");
        return true;
    } else if (gagne(2)) {
        System.out.println("Le joueur 2 a gagné !");
        return true;
    }

   
    boolean egalite = true;
    for (int i = 0; i < 4; i++) {
        for (int j = 0; j < 4; j++) {
            if (platJeu.getSommetCase(i, j) == -1) {
                egalite = false; 
                break;
            }
        }
    }

    if (egalite) {
        System.out.println("La partie se termine par égalité.");
        return true;
    }

    return false; 
}

}

