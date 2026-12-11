import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SelectionJoueurDlg extends javax.swing.JDialog {

    private LesJoueurs lj;
    private Joueur Joueur1, Joueur2; 
    boolean ok; 
    private List<String> joueursDisponibles; 
    private List<String> joueursSelectionnes; 

    public SelectionJoueurDlg(java.awt.Frame parent, boolean modal, LesJoueurs lj) {
        super(parent, modal);
        initComponents(); 
        this.Joueur1 = null; 
        this.Joueur2 = null; 
        this.lj = lj;
        this.joueursDisponibles = new ArrayList<>();
        this.joueursSelectionnes = new ArrayList<>();
        initListeJoueurs(); 
    }

    public Joueur getJoueur1() {
        return this.Joueur1;
    }

    public Joueur getJoueur2() {
        return this.Joueur2;
    }

    public boolean getOk() {
        return this.ok;
    }

    public void initListeJoueurs() {
        
        for (int i = 0; i < this.lj.getNbJoueurs(); i++) {
            this.joueursDisponibles.add(this.lj.getJoueur(i).getPseudo());
        }
        MiseajourListeJoueursDispo(); 
    }

    private void MiseajourListeJoueursDispo() {
        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (String joueur : joueursDisponibles) {
            listModel.addElement(joueur);
        }
        LJoueurDispo.setModel(listModel);
    }

    private void MiseajourListeJoueursSelectionnes() {
        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (String joueur : joueursSelectionnes) {
            listModel.addElement(joueur);
        }
        Ljoueurs.setModel(listModel);
    }

  
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                LesJoueurs lj = new LesJoueurs();
                lj.creationJoueursTest(new LesParties());

                SelectionJoueurDlg dialog = new SelectionJoueurDlg(new javax.swing.JFrame(), true, lj);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PHaut = new javax.swing.JPanel();
        LTitre = new javax.swing.JLabel();
        PCentre = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        LJoueurDispo = new javax.swing.JList<>();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        BAjout = new javax.swing.JButton();
        BRetrait = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        Ljoueurs = new javax.swing.JList<>();
        PBas = new javax.swing.JPanel();
        BValider = new javax.swing.JButton();
        BAnnuler = new javax.swing.JButton();
        LMessage = new javax.swing.JLabel();
        LTitre1 = new javax.swing.JLabel();
        Message = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        LTitre.setText("Selection des  deux joueurs");
        PHaut.add(LTitre);

        getContentPane().add(PHaut, java.awt.BorderLayout.NORTH);

        PCentre.setLayout(new java.awt.GridLayout(1, 3));

        jScrollPane1.setViewportView(LJoueurDispo);

        PCentre.add(jScrollPane1);

        jPanel1.setLayout(new java.awt.GridLayout(4, 1));
        jPanel1.add(jPanel2);

        BAjout.setBackground(new java.awt.Color(240, 240, 240));
        BAjout.setText("==>>");
        BAjout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BAjoutActionPerformed(evt);
            }
        });
        jPanel1.add(BAjout);

        BRetrait.setBackground(new java.awt.Color(240, 240, 240));
        BRetrait.setText("<<==");
        BRetrait.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BRetraitActionPerformed(evt);
            }
        });
        jPanel1.add(BRetrait);
        jPanel1.add(jPanel3);

        PCentre.add(jPanel1);

        jScrollPane2.setViewportView(Ljoueurs);

        PCentre.add(jScrollPane2);

        getContentPane().add(PCentre, java.awt.BorderLayout.CENTER);

        BValider.setText("Valider");
        BValider.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BValiderActionPerformed(evt);
            }
        });
        PBas.add(BValider);

        BAnnuler.setText("Annuler");
        BAnnuler.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BAnnulerActionPerformed(evt);
            }
        });
        PBas.add(BAnnuler);
        PBas.add(LMessage);

        LTitre1.setText("Message :");
        PBas.add(LTitre1);
        PBas.add(Message);

        getContentPane().add(PBas, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BAjoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BAjoutActionPerformed
    int ind = this.LJoueurDispo.getSelectedIndex();
        if (ind == -1) {
            Message.setText("Veuillez sélectionner un joueur à ajouter.");
            return;
        }

        String ps = LJoueurDispo.getSelectedValue();
        
        
        if (joueursSelectionnes.size() < 2) {
            joueursDisponibles.remove(ps);
            joueursSelectionnes.add(ps);
            MiseajourListeJoueursDispo();
            MiseajourListeJoueursSelectionnes();
            Message.setText("");
        } else {
            Message.setText("Deux joueurs sont déjà sélectionnés.");
        }



    }//GEN-LAST:event_BAjoutActionPerformed

    private void BRetraitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BRetraitActionPerformed
    int ind = this.Ljoueurs.getSelectedIndex();
        if (ind != -1) {
            String ps = this.Ljoueurs.getSelectedValue();
            joueursSelectionnes.remove(ps); 
            joueursDisponibles.add(ps);
            MiseajourListeJoueursDispo();
            MiseajourListeJoueursSelectionnes();
            Message.setText("");
        }
    }//GEN-LAST:event_BRetraitActionPerformed

    private void BValiderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BValiderActionPerformed
  if (joueursSelectionnes.size() == 2) {
            String ps1 = joueursSelectionnes.get(0);
            String ps2 = joueursSelectionnes.get(1);
            this.Joueur1 = this.lj.rechJoueur(ps1);
            this.Joueur2 = this.lj.rechJoueur(ps2);
            this.ok = true;
            this.setVisible(false);
            this.dispose();
        } else {
            Message.setText("Il faut deux joueurs pour commencer.");
        }
    }//GEN-LAST:event_BValiderActionPerformed

    private void BAnnulerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BAnnulerActionPerformed

    this.ok = false; 
    this.setVisible(false); 
    this.dispose(); 
    }//GEN-LAST:event_BAnnulerActionPerformed

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BAjout;
    private javax.swing.JButton BAnnuler;
    private javax.swing.JButton BRetrait;
    private javax.swing.JButton BValider;
    private javax.swing.JList<String> LJoueurDispo;
    private javax.swing.JLabel LMessage;
    private javax.swing.JLabel LTitre;
    private javax.swing.JLabel LTitre1;
    private javax.swing.JList<String> Ljoueurs;
    private javax.swing.JTextField Message;
    private javax.swing.JPanel PBas;
    private javax.swing.JPanel PCentre;
    private javax.swing.JPanel PHaut;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    // End of variables declaration//GEN-END:variables
}






