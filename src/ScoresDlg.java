
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

// Boîte de dialogue personnalisée pour afficher les scores des joueurs sous forme graphique et textuelle.
public class ScoresDlg extends javax.swing.JDialog {

    private LesJoueurs lesJo;                // Liste des joueurs
    private LesParties lesPa;                // Liste des parties 
    private int[] classementJoueurs;         // Indices des joueurs triés par nombre de victoires décroissant
    private Color[] couleursJoueurs;         // Couleurs aléatoires associées à chaque joueur pour le camembert

   

    /**
     * Constructeur de la boîte de dialogue ScoresDlg.
     * Initialise les données, les composants Swing et l'affichage.
     */
    public ScoresDlg(java.awt.Frame parent, boolean modal, LesJoueurs lesJoueurs, LesParties lesParties) {
        super(parent, modal);
        this.lesJo = lesJoueurs;
        this.lesPa = lesParties;

        // Initialisation des tableaux de classement et de couleurs
        this.classementJoueurs = new int[lesJo.getNbJoueurs()];
        this.couleursJoueurs = new Color[lesJo.getNbJoueurs()]; 

        couleur = new JPanel();

        initClassement();              // Trie les joueurs selon le nombre de victoires et assigne une couleur
        initComponents();              // Génère les composants de l'interface (généré par NetBeans)
        dessineGraphiqueCamembert();  // Crée un JPanel avec affichage personnalisé du camembert
        ajouterBoutonsCouleur();      // Ajoute un bouton par joueur avec la légende et pourcentage
    }

    /**
     * Trie les joueurs par nombre de victoires décroissant,
     * puis génère une couleur aléatoire unique pour chacun.
     */
    private void initClassement() {
        for (int i = 0; i < lesJo.getNbJoueurs(); i++) {
            classementJoueurs[i] = i;
        }

        // Tri du tableau classementJoueurs selon les victoires (tri à bulles simple)
        for (int i = 0; i < lesJo.getNbJoueurs() - 1; i++) {
            for (int j = i + 1; j < lesJo.getNbJoueurs(); j++) {
                int v1 = lesJo.getJoueur(classementJoueurs[i]).getNbpartiesGagnees();
                int v2 = lesJo.getJoueur(classementJoueurs[j]).getNbpartiesGagnees();
                if (v2 > v1) {
                    int tmp = classementJoueurs[i];
                    classementJoueurs[i] = classementJoueurs[j];
                    classementJoueurs[j] = tmp;
                }
            }
        }

        // Attribution de couleurs aléatoires aux joueurs
        for (int i = 0; i < lesJo.getNbJoueurs(); i++) {
            couleursJoueurs[i] = new Color((float) Math.random(), (float) Math.random(), (float) Math.random());
        }
    }

    /**
     * Crée un graphique de type camembert représentant les scores (victoires) des joueurs.
     * Le dessin se fait en utilisant la méthode paintComponent()..
     */
    private void dessineGraphiqueCamembert() {
        Graphique = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                int nbJoueurs = lesJo.getNbJoueurs();
                int totalVictoires = 0;
                int[] tabVictoires = new int[nbJoueurs];

                // Récupération du total des victoires pour calculer les pourcentages
                for (int i = 0; i < nbJoueurs; i++) {
                    Joueur joueur = lesJo.getJoueur(classementJoueurs[i]);
                    tabVictoires[i] = joueur.getNbpartiesGagnees();
                    totalVictoires += tabVictoires[i];
                }

                // Si personne n’a gagné, pas de dessin
                if (totalVictoires == 0) return;

                int centreX = getWidth() / 2;
                int centreY = getHeight() / 2;
                int rayon = Math.min(getWidth(), getHeight()) / 3;

                // Dessine les parts du camembert
                int angleDepart = 0;
                for (int i = 0; i < nbJoueurs; i++) {
                    int angle = (int) Math.round((tabVictoires[i] / (double) totalVictoires) * 360);
                    // la dernière part va jusqu'au bout, sinon les arrondis laissent un trou dans le camembert
                    if (i == nbJoueurs - 1) angle = 360 - angleDepart;
                    g.setColor(couleursJoueurs[i]);
                    g.fillArc(centreX - rayon, centreY - rayon, 2 * rayon, 2 * rayon, angleDepart, angle);
                    angleDepart += angle;
                }

             
            }
        };

        // Intégration du graphique au centre de la boîte de dialogue
        this.setLayout(new BorderLayout());
        this.add(Graphique, BorderLayout.CENTER);
        this.add(couleur, BorderLayout.SOUTH);
    }

    /**
     * Crée un bouton par joueur avec sa couleur et son pourcentage de victoires.
     */
    private void ajouterBoutonsCouleur() {
        couleur.setLayout(new GridLayout(1, lesJo.getNbJoueurs()));

        int totalVictoires = 0;
        for (int i = 0; i < lesJo.getNbJoueurs(); i++) {
            totalVictoires += lesJo.getJoueur(classementJoueurs[i]).getNbpartiesGagnees();
        }

        for (int i = 0; i < lesJo.getNbJoueurs(); i++) {
            Joueur joueur = lesJo.getJoueur(classementJoueurs[i]);
            int victoires = joueur.getNbpartiesGagnees();
            double pourcentage = totalVictoires > 0 ? (victoires / (double) totalVictoires) * 100 : 0;

            String texte = joueur.getPseudo() + " (" + String.format("%.2f", pourcentage) + "%)";
            JButton bouton = new JButton(texte);
            bouton.setBackground(couleursJoueurs[i]);
            // un clic sur le bouton affiche les statistiques du joueur
            bouton.addActionListener(e -> JOptionPane.showMessageDialog(this, joueur.toString(),
                    "Statistiques de " + joueur.getPseudo(), JOptionPane.INFORMATION_MESSAGE));
            couleur.add(bouton);
        }
    }

    

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                LesJoueurs lesJoueurs = new LesJoueurs();
                LesParties lesParties = new LesParties();

                ScoresDlg dialog = new ScoresDlg(new javax.swing.JFrame(), true, lesJoueurs, lesParties);

          
                dialog.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosing(WindowEvent e) {
                        System.exit(0);
                    }
                });

                dialog.setVisible(true);
            }
        });
    }



    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PHaut = new javax.swing.JPanel();
        LTitre = new javax.swing.JLabel();
        couleur = new javax.swing.JPanel();
        Graphique = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        LTitre.setText("Scores et Statistiques");
        PHaut.add(LTitre);

        javax.swing.GroupLayout GraphiqueLayout = new javax.swing.GroupLayout(Graphique);
        Graphique.setLayout(GraphiqueLayout);
        GraphiqueLayout.setHorizontalGroup(
            GraphiqueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        GraphiqueLayout.setVerticalGroup(
            GraphiqueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(couleur, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(Graphique, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(PHaut, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(232, Short.MAX_VALUE)
                .addComponent(Graphique, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(couleur, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(PHaut, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 240, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Graphique;
    private javax.swing.JLabel LTitre;
    private javax.swing.JPanel PHaut;
    private javax.swing.JPanel couleur;
    // End of variables declaration//GEN-END:variables

}