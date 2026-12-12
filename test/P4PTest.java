import static org.junit.jupiter.api.Assertions.*;

import java.awt.Rectangle;
import java.lang.reflect.Field;
import javax.swing.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

/**
 * Tests du jeu P4P : règles (Jeu, Plateau), données (Joueur, Partie, LesParties)
 * et interface (de vraies parties jouées en cliquant sur les cases).
 * Les tests d'interface ont besoin d'un écran : en intégration continue ils tournent sous Xvfb.
 */
class P4PTest {

    // ------------------------------------------------------------------ données

    @Test
    void lesPartiesDeTestNeSontCompteesQuUneFois() {
        LesParties lp = new LesParties();
        LesJoueurs lj = new LesJoueurs();
        lj.creationJoueursTest(lp);
        Joueur mario = lj.rechJoueur("Mario"), sonic = lj.rechJoueur("Sonic");
        assertEquals(4, lp.getNbPartie());
        assertEquals(4, mario.getNba());
        assertEquals(3, mario.getNbpartiesGagnees());
        assertEquals(1, mario.getNbpartiesPerdues());
        assertEquals(0, mario.getNbpartiesNul());
        assertEquals(1, sonic.getNbpartiesGagnees());
        assertEquals(3, sonic.getNbpartiesPerdues());
    }

    @Test
    void uneVictoireEstEnregistreeChezLesDeuxJoueurs() {
        Joueur a = new Joueur("A"), b = new Joueur("B");
        new Partie(a, b, 7, 2); // le joueur 2 gagne
        assertEquals(1, b.getNbpartiesGagnees());
        assertEquals(1, a.getNbpartiesPerdues());
        new Partie(a, b, 9, 0); // match nul
        assertEquals(1, a.getNbpartiesNul());
        assertEquals(1, b.getNbpartiesNul());
    }

    @Test
    void getAdversairesListeChaqueAdversaireUneFois() {
        LesParties lp = new LesParties();
        LesJoueurs lj = new LesJoueurs();
        lj.creationJoueursTest(lp);
        Joueur mario = lj.rechJoueur("Mario");
        new Partie(mario, new Joueur("Luigi"), 9, 1);
        assertEquals(2, mario.getAdversaires().getNbJoueurs()); // Sonic et Luigi
    }

    @Test
    void rechPartieTrouveToutesLesPartiesDUnJoueur() {
        LesParties lp = new LesParties();
        new LesJoueurs().creationJoueursTest(lp);
        assertEquals(4, lp.rechPartie("Sonic").getNbPartie());
        assertEquals(0, lp.rechPartie("Personne").getNbPartie());
    }

    // ------------------------------------------------------------------ règles

    @Test
    void auDepartChaqueCoinContientDeuxGaletsNeutres() {
        Plateau p = new Jeu().getPlateau();
        int[][] coins = {{0, 0}, {0, 3}, {3, 0}, {3, 3}};
        for (int[] c : coins) {
            assertEquals(2, p.getCase(c[0], c[1]).getNbPions());
            assertEquals(0, p.getSommetCase(c[0], c[1]));
        }
        assertTrue(p.getCase(1, 1).estVide());
    }

    @Test
    void quatreSommetsAlignesFontGagner() {
        Jeu ligne = new Jeu();
        for (int y = 0; y < 4; y++) ligne.getPlateau().deposePion(1, 1, y);
        assertTrue(ligne.gagne(1));
        assertFalse(ligne.gagne(2));

        Jeu colonne = new Jeu();
        for (int x = 0; x < 4; x++) colonne.getPlateau().deposePion(2, x, 2);
        assertTrue(colonne.gagne(2));

        Jeu diagonale = new Jeu();
        for (int i = 0; i < 4; i++) diagonale.getPlateau().deposePion(1, i, 3 - i);
        assertTrue(diagonale.gagne(1));
    }

    @Test
    void onSemeSurUneCaseVoisineSansRevenirEnArriere() {
        Jeu j = new Jeu();
        assertTrue(j.adjacent(0, 0, 0, 1));
        assertFalse(j.adjacent(0, 0, 1, 1)); // pas en diagonale
        assertEquals(1, j.jouePion(0, 0, 0, 1, 0, 0, 1)); // retour sur la case précédente
        assertEquals(2, j.jouePion(-1, -1, 0, 0, 2, 2, 1)); // case non voisine
        assertEquals(0, j.jouePion(-1, -1, 0, 0, 0, 1, 1));
        assertEquals(1, j.getPlateau().getSommetCase(0, 1));
    }

    // ------------------------------------------------------------------ interface

    private P4P f;

    private Object champ(String nom) throws Exception {
        Field x = P4P.class.getDeclaredField(nom);
        x.setAccessible(true);
        return x.get(f);
    }

    private void ouvrir() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            f = new P4P();
            f.setSize(800, 600);
            f.setLocation(100, 50);
            f.setVisible(true);
        });
    }

    @AfterEach
    void fermer() throws Exception {
        if (f != null) SwingUtilities.invokeAndWait(f::dispose);
    }

    private void clic(int idx) throws Exception {
        JPanel centre = (JPanel) champ("PCentre");
        SwingUtilities.invokeAndWait(() -> ((JButton) ((JPanel) centre.getComponent(idx)).getComponent(0)).doClick());
    }

    /** Joue un tour : première case non vide, puis semis sur des cases voisines. */
    private void joueTour() throws Exception {
        Plateau p = (Plateau) champ("PJeu");
        int depart = -1;
        for (int i = 0; i < 16 && depart < 0; i++) if (!p.getCase(i / 4, i % 4).estVide()) depart = i;
        clic(depart);
        int px = -1, py = -1, x = depart / 4, y = depart % 4;
        int[][] d = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        while ((boolean) champ("selection") && !(boolean) champ("finPartie")) {
            int k = 0, nx, ny;
            do { nx = x + d[k][0]; ny = y + d[k][1]; k++; }
            while (!(nx >= 0 && nx < 4 && ny >= 0 && ny < 4 && !(nx == px && ny == py)));
            clic(nx * 4 + ny);
            px = x; py = y; x = nx; y = ny;
        }
    }

    @Test
    void laCaseRamasseeEstVideeEtSesGaletsPassentEnMain() throws Exception {
        ouvrir();
        clic(0); // coin haut-gauche : 2 galets neutres + 1 galet du joueur
        assertTrue(((Plateau) champ("PJeu")).getCase(0, 0).estVide());
        assertEquals(3, ((JPanel) champ("PPions")).getComponentCount());
        assertEquals(7, (int) champ("nbgj1"));
    }

    @Test
    void unePartieCompleteSeTermineEtEstEnregistree() throws Exception {
        ouvrir();
        Rectangle avant = f.getBounds();
        LesParties lp = (LesParties) champ("lp");
        int partiesAvant = lp.getNbPartie();
        int tours = 0;
        while (!(boolean) champ("finPartie") && tours < 40) { joueTour(); tours++; }
        assertTrue((boolean) champ("finPartie"));
        assertTrue(tours <= 16, "8 galets par joueur : 16 tours au plus");
        assertEquals(partiesAvant + 1, lp.getNbPartie());
        assertEquals(avant, f.getBounds(), "la fenêtre ne doit ni bouger ni changer de taille");
    }

    @Test
    void rejouerAnnuleLeTourEnCours() throws Exception {
        ouvrir();
        clic(0);
        assertTrue((boolean) champ("selection"));
        JMenuItem rejouer = (JMenuItem) champ("BRejouer");
        SwingUtilities.invokeAndWait(rejouer::doClick);
        assertFalse((boolean) champ("selection"));
        assertEquals(0, ((JPanel) champ("PPions")).getComponentCount());
        assertEquals(2, ((Plateau) champ("PJeu")).getCase(0, 0).getNbPions());
        assertEquals(8, (int) champ("nbgj1"));
    }

    @Test
    void plusDeGaletsDonneMatchNul() throws Exception {
        ouvrir();
        Field g2 = P4P.class.getDeclaredField("nbgj2");
        g2.setAccessible(true);
        g2.set(f, 1); // le joueur 2 n'a plus qu'un galet
        LesParties lp = (LesParties) champ("lp");
        int n = lp.getNbPartie();
        for (int i = 0; i < 3 && !(boolean) champ("finPartie"); i++) joueTour();
        assertTrue((boolean) champ("finPartie"));
        assertEquals(n + 1, lp.getNbPartie());
    }
}
