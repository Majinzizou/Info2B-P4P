import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.*;

public class P4P extends javax.swing.JFrame {
    private LesJoueurs listeJ;
    private Joueur joueur1;
    private Joueur joueur2;
    private int joueurCourant;
    private Jeu lejeu;
    private Plateau PJeu;
    private LesParties lp;
    private int nbgj1;
    private int nbgj2;
    private int xsel, ysel;
    private Case caseCourante;
    private int nbPionsDepot;
    private int xa, ya;
    private int xd, yd;
    private int pxd, pyd;
    private int compt;
    private boolean selection;
    private boolean finPartie;
    boolean ok;
    public P4P() {
        initComponents();
        this.lp = new LesParties();
        this.listeJ = new LesJoueurs();
        this.listeJ.creationJoueursTest(this.lp);

        this.joueur1 = this.listeJ.getJoueur(0);
        this.joueur2 = this.listeJ.getJoueur(1);

        this.lejeu = new Jeu();
        this.PJeu = lejeu.getPlateau();
        afficheJoueurs();
        initPanneau();
        affichePanneau();
        this.PJeu.afficheValPlateau();
        this.joueurCourant = 1;
        this.nbgj1 = 8;
        this.nbgj2 = 8;
        this.compt = 0;
        this.caseCourante = null;
        this.selection = false;
        this.finPartie = false;
        Message.setText("C'est au joueur 1 de jouer");
    }

    public void afficheJoueurs() {
    if (this.joueur1 != null) {
        this.jLabel2.setText(this.joueur1.getPseudo());
        jPanel9.setBackground(Color.red);
        this.jButton1.setIcon(this.joueur1.getPhoto());
    }
    
    if (this.joueur2 != null) {
        this.jLabel4.setText(this.joueur2.getPseudo());
        jPanel12.setBackground(Color.gray);
        this.jButton2.setIcon(this.joueur2.getPhoto());
    }
}


private void initPanneau() {
    PCentre.removeAll(); 
    for (int i = 0; i < 16; i++) {
        JPanel pan = new JPanel();
        pan.setLayout(new GridLayout(2, 1));
        JButton BH = new JButton();
        BH.setName("" + i);
        BH.setBackground(Color.yellow);
        BH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                traitementActionPerformed(evt);
            }
        });
        pan.add(BH);
        JPanel PB = new JPanel();
        PB.setBackground(Color.yellow);
        pan.add(PB);
        PCentre.add(pan);
    }
    PCentre.revalidate(); 
    PCentre.repaint();    
}


    private void traitementActionPerformed(java.awt.event.ActionEvent evt) {
        if (!finPartie) {
            JButton jb = (JButton) evt.getSource();
            int num = Integer.parseInt(jb.getName());
            int x = num / 4;
            int y = num % 4;
            Message.setText("");
            if (!this.selection) {
                if (PJeu.getCase(x, y).estVide()) {
                    this.Message.setText("Case vide !");
                } else {
                    this.compt++;
                    selection = true;
                    this.xsel = x;
                    this.ysel = y;
                    this.xd = x;
                    this.yd = y;
                    this.pxd = -1;
                    this.pyd = -1;
                    this.PJeu.deposePion(joueurCourant, xsel, ysel);
                    // le joueur vient de poser un de ses galets : il en a un de moins
                    if (joueurCourant == 1) this.nbgj1--;
                    else this.nbgj2--;
                    this.caseCourante = new Case();
                    for (int i = 0; i < this.PJeu.getCase(xsel, ysel).getNbPions(); i++)
                        this.caseCourante.empilePion(this.PJeu.getCase(xsel, ysel).getValCase(i));
                    this.nbPionsDepot = this.caseCourante.getNbPions();
                    // on vide la case AVANT de rafraîchir : sinon la pile ramassée restait affichée sur le plateau
                    this.PJeu.getCase(xsel, ysel).videCase();
                    affichePanneau();
                    afficheCaseCourante();
                }
            } else {
                if (this.nbPionsDepot != 0) {
                    this.xa = x;
                    this.ya = y;
                    int val = this.caseCourante.getValCase(0);
                    int code = this.lejeu.jouePion(pxd, pyd, xd, yd, xa, ya, val);
                    if (code == 0) {
                        this.nbPionsDepot--;
                        this.caseCourante.defilePion();
                        pxd = xd;
                        pyd = yd;
                        xd = xa;
                        yd = ya;
                        affichePanneau();
                        afficheCaseCourante();
                        if (this.nbPionsDepot == 0) traiteFinTour();
                    } else {
                        this.Message.setText("Mouvement Impossible");
                    }
                }
            }
        }
    }

    private void affichePanneau() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int num = i * 4 + j;
                JPanel pan = (JPanel) this.PCentre.getComponent(num);
                JButton BH = (JButton) pan.getComponent(0);
                int val = this.PJeu.getSommetCase(i, j);
                if (val == -1) BH.setBackground(Color.yellow);
                else if (val == 0) BH.setBackground(Color.orange);
                else if (val == 1) BH.setBackground(Color.red);
                else if (val == 2) BH.setBackground(new Color(101, 52, 0));
                JPanel PB = (JPanel) pan.getComponent(1);
                PB.setBackground(Color.yellow);
                PB.removeAll();
                Case c = this.PJeu.getCase(i, j);
                int nbPions = c.getNbPions();
                PB.setLayout(new GridLayout(1, nbPions));
                for (int k = 0; k < nbPions - 1; k++) {
                    JButton btPion = new JButton();
                    int valeur = c.getValCase(k);
                    if (valeur == 0) btPion.setBackground(Color.ORANGE);
                    else if (valeur == 1) btPion.setBackground(Color.RED);
                    else if (valeur == 2) btPion.setBackground(new Color(101, 52, 0));
                    PB.add(btPion);
                }
            }
        }
        // on rafraîchit le plateau une seule fois, sans redimensionner la fenêtre
        this.PCentre.revalidate();
        this.PCentre.repaint();
    }

    private void traiteFinTour() {
        this.selection = false;
        this.PJeu.afficheValPlateau();
        if (this.lejeu.gagne(joueurCourant)) {
            Message.setText("joueur " + joueurCourant + " a gagné");
            Partie part = new Partie(this.joueur1, this.joueur2, this.compt, this.joueurCourant);
            this.lp.ajoutePartie(part);
            this.compt = 0;
            this.finPartie = true;
        } else if (this.joueurCourant == 1) {
            this.joueurCourant = 2;
            if (this.nbgj2 == 0) matchNul();
            else Message.setText("C'est au joueur 2 de jouer");
        } else {
            this.joueurCourant = 1;
            if (this.nbgj1 == 0) matchNul();
            else Message.setText("C'est au joueur 1 de jouer");
        }
        affichePanneau();
    }

    // plus de galets à poser : la partie est nulle, on l'enregistre comme les victoires
    private void matchNul() {
        Message.setText("Match nul");
        this.lp.ajoutePartie(new Partie(this.joueur1, this.joueur2, this.compt, 0));
        this.compt = 0;
        this.finPartie = true;
    }

    // remet tout à zéro pour une nouvelle partie (y compris un tour en cours)
    private void nouvellePartie() {
        this.lejeu = new Jeu();
        this.PJeu = lejeu.getPlateau();
        this.joueurCourant = 1;
        this.nbgj1 = 8;
        this.nbgj2 = 8;
        this.compt = 0;
        this.finPartie = false;
        this.selection = false;
        this.caseCourante = null;
        this.nbPionsDepot = 0;
        this.PPions.removeAll();
        this.PPions.revalidate();
        this.PPions.repaint();
        Message.setText("C'est au joueur " + joueurCourant + " de jouer");
        affichePanneau();
        afficheJoueurs();
    }

    private void afficheCaseCourante() {
        if (this.caseCourante != null) {
            PPions.removeAll();
            int nbPions = this.nbPionsDepot;
            PPions.setLayout(new GridLayout(nbPions, 1));
            for (int k = 0; k < nbPions; k++) {
                JButton panPion = new JButton();
                int v = this.caseCourante.getValCase(k);
                switch (v) {
                    case 0 -> panPion.setBackground(Color.orange);
                    case 1 -> panPion.setBackground(Color.red);
                    case 2 -> panPion.setBackground(new Color(101, 51, 0));
                }
                PPions.add(panPion);
            }
        } else PPions.removeAll();
        // on met juste à jour le panneau (la fenêtre ne doit pas bouger ni changer de taille)
        this.PPions.revalidate();
        this.PPions.repaint();
    }

 
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PCentre = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        PPions = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        Message = new javax.swing.JTextField();
        jMenuBar1 = new javax.swing.JMenuBar();
        MJeu = new javax.swing.JMenu();
        BRejouer = new javax.swing.JMenuItem();
        BQuitter = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        BSelectionner = new javax.swing.JMenuItem();
        AjouterJou = new javax.swing.JMenuItem();
        BVisualiser = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        BClassement = new javax.swing.JMenuItem();
        BScore = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PCentre.setLayout(new java.awt.GridLayout(4, 4, 10, 10));
        getContentPane().add(PCentre, java.awt.BorderLayout.CENTER);

        jPanel2.setLayout(new java.awt.GridLayout(2, 1));

        jPanel5.setLayout(new java.awt.GridLayout(2, 1));

        jPanel7.setLayout(new java.awt.GridLayout(3, 1));

        jLabel1.setText("Joueur 1:");
        jPanel7.add(jLabel1);

        jLabel2.setText("Pseudo joueur1");
        jPanel7.add(jLabel2);

        jPanel9.setLayout(new java.awt.GridLayout(1, 1));
        jPanel7.add(jPanel9);

        jPanel5.add(jPanel7);

        jPanel8.setLayout(new java.awt.GridLayout(1, 1));
        jPanel8.add(jButton1);

        jPanel5.add(jPanel8);

        jPanel2.add(jPanel5);

        jPanel6.setLayout(new java.awt.GridLayout(2, 1));

        jPanel10.setLayout(new java.awt.GridLayout(3, 1));

        jLabel3.setText("Joueur 2:");
        jPanel10.add(jLabel3);

        jLabel4.setText("Pseudo joueur2");
        jPanel10.add(jLabel4);

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 101, Short.MAX_VALUE)
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 22, Short.MAX_VALUE)
        );

        jPanel10.add(jPanel12);

        jPanel6.add(jPanel10);

        jPanel11.setLayout(new java.awt.GridLayout(1, 1));

        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel11.add(jButton2);

        jPanel6.add(jPanel11);

        jPanel2.add(jPanel6);

        getContentPane().add(jPanel2, java.awt.BorderLayout.WEST);

        jPanel3.setLayout(new java.awt.GridLayout(2, 1));

        jPanel13.setLayout(new java.awt.GridLayout(2, 1));

        jLabel5.setText("Galets à deposer");
        jPanel13.add(jLabel5);

        javax.swing.GroupLayout PPionsLayout = new javax.swing.GroupLayout(PPions);
        PPions.setLayout(PPionsLayout);
        PPionsLayout.setHorizontalGroup(
            PPionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 109, Short.MAX_VALUE)
        );
        PPionsLayout.setVerticalGroup(
            PPionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 68, Short.MAX_VALUE)
        );

        jPanel13.add(PPions);

        jPanel3.add(jPanel13);

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 109, Short.MAX_VALUE)
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 137, Short.MAX_VALUE)
        );

        jPanel3.add(jPanel14);

        getContentPane().add(jPanel3, java.awt.BorderLayout.EAST);

        jLabel6.setText("Message:");
        jPanel4.add(jLabel6);

        Message.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MessageActionPerformed(evt);
            }
        });
        jPanel4.add(Message);

        getContentPane().add(jPanel4, java.awt.BorderLayout.SOUTH);

        MJeu.setText("Jeu");

        BRejouer.setText("Rejouer");
        BRejouer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BRejouerActionPerformed(evt);
            }
        });
        MJeu.add(BRejouer);

        BQuitter.setText("Quitter");
        BQuitter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BQuitterActionPerformed(evt);
            }
        });
        MJeu.add(BQuitter);

        jMenuBar1.add(MJeu);

        jMenu2.setText("Joueurs");

        BSelectionner.setText("Selectioner");
        BSelectionner.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BSelectionnerActionPerformed(evt);
            }
        });
        jMenu2.add(BSelectionner);

        AjouterJou.setText("Ajouter");
        AjouterJou.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AjouterJouActionPerformed(evt);
            }
        });
        jMenu2.add(AjouterJou);

        BVisualiser.setText("Visualiser");
        BVisualiser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BVisualiserActionPerformed(evt);
            }
        });
        jMenu2.add(BVisualiser);

        jMenuBar1.add(jMenu2);

        jMenu3.setText("Statistiques");

        BClassement.setText("Classement");
        BClassement.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BClassementActionPerformed(evt);
            }
        });
        jMenu3.add(BClassement);

        BScore.setText("Score");
        BScore.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BScoreActionPerformed(evt);
            }
        });
        jMenu3.add(BScore);

        jMenuBar1.add(jMenu3);

        setJMenuBar(jMenuBar1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void MessageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MessageActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_MessageActionPerformed

    private void BVisualiserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BVisualiserActionPerformed
        // TODO add your handling code here:
        VisuJoueurDlg diag= new VisuJoueurDlg(this,true,this.listeJ);
         diag.setSize(800, 600);
        diag.setVisible(true);
        
    }//GEN-LAST:event_BVisualiserActionPerformed

    private void AjouterJouActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AjouterJouActionPerformed
       SaisieJoueurDlg sj = new SaisieJoueurDlg(P4P.this, true, this.listeJ);
        // la taille doit être fixée avant setVisible : la boîte est modale, setVisible ne rend la main qu'à sa fermeture
        sj.setSize(600, 600);
        sj.setLocationRelativeTo(this);
        sj.setVisible(true);
    }//GEN-LAST:event_AjouterJouActionPerformed

    private void BSelectionnerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BSelectionnerActionPerformed

    SelectionJoueurDlg diag = new SelectionJoueurDlg(this, true, this.listeJ);
    diag.setVisible(true);
    
    
    if (diag.getOk()) { 
        
        this.joueur1 = diag.getJoueur1();
        this.joueur2 = diag.getJoueur2();
        nouvellePartie();
    }

      
    }//GEN-LAST:event_BSelectionnerActionPerformed

    private void BClassementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BClassementActionPerformed
        ClassementDlg dialog = new ClassementDlg(this, true, listeJ, lp);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

    }//GEN-LAST:event_BClassementActionPerformed

    private void BQuitterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BQuitterActionPerformed
    System.exit(0);
    }//GEN-LAST:event_BQuitterActionPerformed

    private void BScoreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BScoreActionPerformed

ScoresDlg dialog = new ScoresDlg(this, true, listeJ, lp);
dialog.setSize(600, 400); 
dialog.setVisible(true);

    }//GEN-LAST:event_BScoreActionPerformed

    private void BRejouerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BRejouerActionPerformed
        nouvellePartie();
    }//GEN-LAST:event_BRejouerActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(P4P.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(P4P.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(P4P.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(P4P.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                P4P nouveau= new P4P();
                nouveau.setSize(800,600);
                nouveau.setLocation(500,100);
                nouveau.setVisible(true);
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem AjouterJou;
    private javax.swing.JMenuItem BClassement;
    private javax.swing.JMenuItem BQuitter;
    private javax.swing.JMenuItem BRejouer;
    private javax.swing.JMenuItem BScore;
    private javax.swing.JMenuItem BSelectionner;
    private javax.swing.JMenuItem BVisualiser;
    private javax.swing.JMenu MJeu;
    private javax.swing.JTextField Message;
    private javax.swing.JPanel PCentre;
    private javax.swing.JPanel PPions;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    // End of variables declaration//GEN-END:variables
}
