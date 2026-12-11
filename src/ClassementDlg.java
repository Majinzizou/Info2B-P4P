import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.awt.Color;

public class ClassementDlg extends javax.swing.JDialog {
    private LesJoueurs lesJo;
    private LesParties lesPa;
    private int tabC[]; 
    private ArrayList<String> joueursSelectionnes = new ArrayList<>();
    private Joueur Joueur1;
    private Joueur Joueur2;
    private boolean ok = false;
    private LesJoueurs lj;


    public ClassementDlg(java.awt.Frame parent, boolean modal, LesJoueurs lesj, LesParties lp) {
        super(parent, modal);
        initComponents();
        this.lesJo = lesj;
        this.lesPa = lp;
        this.lj = lesj;
        Edition.setText(this.lesJo.toString());
        this.tabC = new int[this.lesJo.getNbJoueurs()];
        initClassement();
        initListeJoueursClasses();
        
    }


    private void initClassement() {
        for (int i = 0; i < this.lesJo.getNbJoueurs(); i++) {
            tabC[i] = i;
        }

        for (int i = 0; i < this.lesJo.getNbJoueurs() - 1; i++) {
            for (int j = i + 1; j < this.lesJo.getNbJoueurs(); j++) {
                if (this.lesJo.getJoueur(tabC[j]).getNbpartiesGagnees() >
                    this.lesJo.getJoueur(tabC[i]).getNbpartiesGagnees()) {
                    int temp = tabC[i];
                    tabC[i] = tabC[j];
                    tabC[j] = temp;
                }
            }
        }
    }

    private void initListeJoueursClasses() {
        DefaultListModel<String> modele = new DefaultListModel<String>();
        for (int i = 0; i < this.lesJo.getNbJoueurs(); i++) {
            int indiceJoueur = tabC[i];
            String pseudo = (i + 1) + " - " + this.lesJo.getJoueur(indiceJoueur).getPseudo();
            modele.addElement(pseudo);
        }
        ListeClassement.setModel(modele);
    }

    private void dessineHisto() {
        Graphics g = PanHisto.getGraphics();
        int nbJo = this.lesJo.getNbJoueurs();
        int nbPa = Math.max(1, this.lesPa.getNbPartie()); 

        int largeurMax = this.PanHisto.getWidth() - 100;
        int hautMax = this.PanHisto.getHeight() - 100;
        int decalageLarg = 50;
        int largRect = largeurMax / nbJo;

        for (int i = 0; i < nbJo; i++) {
            Joueur jo = this.lesJo.getJoueur(tabC[i]);
            int nbVic = jo.getNbpartiesGagnees();
            int hauteurRect = (int)(((double)nbVic / nbPa) * hautMax);

            
            Color c = new Color((float)Math.random(), (float)Math.random(), (float)Math.random());
            g.setColor(c);

           
            int x = decalageLarg + i * largRect;
            int y = PanHisto.getHeight() - hauteurRect - 30;
            g.fillRect(x, y, largRect - 10, hauteurRect);

            
            g.setColor(Color.BLACK);
            g.drawString(jo.getPseudo(), x, PanHisto.getHeight() - 15);
            g.drawString(nbVic + " victoires", x, PanHisto.getHeight() - 2);
        }
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g); 
         if (lesPa != null) {
        dessineHisto();
    }
    }

    @SuppressWarnings("unchecked")
    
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
            java.util.logging.Logger.getLogger(ClassementDlg.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ClassementDlg.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ClassementDlg.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ClassementDlg.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                LesJoueurs lj = new LesJoueurs(); 
                LesParties lp = new LesParties();
                ClassementDlg dialog = new ClassementDlg(new javax.swing.JFrame(), true,lj,lp);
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
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PHaut = new javax.swing.JPanel();
        LTitre = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        PanHisto = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        ListeClassement = new javax.swing.JList<>();
        jScrollPane7 = new javax.swing.JScrollPane();
        Edition = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        LTitre.setText("Classement");
        PHaut.add(LTitre);

        jPanel7.setLayout(new java.awt.GridLayout(1, 2));

        javax.swing.GroupLayout PanHistoLayout = new javax.swing.GroupLayout(PanHisto);
        PanHisto.setLayout(PanHistoLayout);
        PanHistoLayout.setHorizontalGroup(
            PanHistoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 200, Short.MAX_VALUE)
        );
        PanHistoLayout.setVerticalGroup(
            PanHistoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 240, Short.MAX_VALUE)
        );

        jPanel7.add(PanHisto);

        jPanel8.setLayout(new java.awt.GridLayout(2, 1));

        ListeClassement.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane5.setViewportView(ListeClassement);

        jPanel8.add(jScrollPane5);

        Edition.setColumns(20);
        Edition.setRows(5);
        jScrollPane7.setViewportView(Edition);

        jPanel8.add(jScrollPane7);

        jPanel7.add(jPanel8);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(PHaut, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(PHaut, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(249, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(30, 30, 30)
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea Edition;
    private javax.swing.JLabel LTitre;
    private javax.swing.JList<String> ListeClassement;
    private javax.swing.JPanel PHaut;
    private javax.swing.JPanel PanHisto;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane7;
    // End of variables declaration//GEN-END:variables
}
