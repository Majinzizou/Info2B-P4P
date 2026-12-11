public class VisuJoueurDlg extends javax.swing.JDialog {
    private LesJoueurs lj;
    private Joueur joueurCourant; 

    public VisuJoueurDlg(java.awt.Frame parent, boolean modal, LesJoueurs lj) {
        super(parent, modal);
        initComponents();
        this.lj = lj;
        this.joueurCourant = this.lj.getJoueur(0);  
        afficheJoueurCourant();
        initListeJoueurs();  
    }

    private void initListeJoueurs() {
        
        ListeJoueurs.removeAllItems();  
        for (int i = 0; i < this.lj.getNbJoueurs(); i++) {
            ListeJoueurs.addItem(this.lj.getJoueur(i).getPseudo());
        }
    }

    private void afficheJoueurCourant() {
       
        Pseudo.setText(this.joueurCourant.getPseudo());
        Niveau.setText("" + this.joueurCourant.getNiveau());
        BPhoto.setIcon(this.joueurCourant.getPhoto());
        Edition.setText(this.joueurCourant.toString());
    }

    


  
      public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            LesJoueurs lj = new LesJoueurs();
            LesParties lp = new LesParties();
          
            lj.creationJoueursTest(lp);

            VisuJoueurDlg dialog = new VisuJoueurDlg(new javax.swing.JFrame(), true, lj);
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

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        ListeJoueurs = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        Pseudo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        Niveau = new javax.swing.JTextField();
        BPhoto = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        Edition = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Joueur à visualiser");
        jPanel1.add(jLabel1);

        ListeJoueurs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ListeJoueursActionPerformed(evt);
            }
        });
        jPanel1.add(ListeJoueurs);

        getContentPane().add(jPanel1, java.awt.BorderLayout.NORTH);

        jPanel2.setLayout(new java.awt.GridLayout(1, 2));

        jPanel3.setLayout(new java.awt.GridLayout(2, 1));

        jPanel4.setLayout(new java.awt.GridLayout(2, 2));

        jLabel2.setText("Pseudo:");
        jPanel4.add(jLabel2);

        Pseudo.setBackground(new java.awt.Color(240, 240, 240));
        Pseudo.setText("jTextField1");
        jPanel4.add(Pseudo);

        jLabel4.setText("Niveau:");
        jPanel4.add(jLabel4);

        Niveau.setBackground(new java.awt.Color(240, 240, 240));
        Niveau.setText("jTextField2");
        jPanel4.add(Niveau);

        jPanel3.add(jPanel4);
        jPanel3.add(BPhoto);

        jPanel2.add(jPanel3);

        Edition.setColumns(20);
        Edition.setRows(5);
        jScrollPane1.setViewportView(Edition);

        jPanel2.add(jScrollPane1);

        getContentPane().add(jPanel2, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ListeJoueursActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ListeJoueursActionPerformed
        // TODO add your handling code here:
        int ind= ListeJoueurs.getSelectedIndex();
        // la liste déclenche aussi cet événement quand on la vide/remplit (indice -1, ou lj pas encore initialisé)
        if (ind < 0 || this.lj == null) return;
        this.joueurCourant= this.lj.getJoueur(ind);
        afficheJoueurCourant();
        
    }//GEN-LAST:event_ListeJoueursActionPerformed

  
   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BPhoto;
    private javax.swing.JTextArea Edition;
    private javax.swing.JComboBox<String> ListeJoueurs;
    private javax.swing.JTextField Niveau;
    private javax.swing.JTextField Pseudo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables

    
}
