

    
import java.util.ArrayList;
import javax.swing.ImageIcon;


public class Joueur {
    private String pseudo;
    private ImageIcon photo; 
    private int niveau; 
    private ArrayList<Joueur> adversaires; 
    private ArrayList<Integer> resultats; 
     

   public Joueur() {
        this.pseudo = "pseudo";
        this.niveau=1;
        this.adversaires= new ArrayList<>();
        this.resultats= new ArrayList<>();
        this.photo = new ImageIcon(getClass().getResource("/Img/joueurDefaut.png"));
    }
   
    public Joueur(String pseudo) {
        this.pseudo = pseudo;
        this.niveau=1;
        this.adversaires= new ArrayList<>();
        this.resultats= new ArrayList<>();
        this.photo = new ImageIcon(getClass().getResource("/Img/joueurDefaut.png"));
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public ImageIcon getPhoto() { 
        return this.photo;
    }

    public void setPhoto(ImageIcon photo) {
        this.photo = photo;
    }

    public int getNiveau() {
        return this.niveau;
    }

    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }
    
    public int getNba()  
    {
        return this.adversaires.size();
    }
    public Joueur getAdversaire(int i) 
    {   if (i>=0 && i< this.adversaires.size())
          return this.adversaires.get(i);
        else return null;
    }
    
    public ArrayList<Integer> getResultatsAdv(String adv) 
    {
        ArrayList<Integer> lst = new ArrayList <>();
        for (int i= 0; i<this.adversaires.size(); i++)
            if (this.adversaires.get(i).pseudo.equals(adv))
                lst.add(this.resultats.get(i));
        return lst;
    }
    
    public LesJoueurs getAdversaires()  
    {
       LesJoueurs lj = new LesJoueurs();
        for (int i=0; i<this.adversaires.size(); i++)
        { Joueur jo = this.adversaires.get(i);
            boolean trouve = false;
            for (int j=0; j< lj.getNbJoueurs() ;j++)
                if (lj.getJoueur(j).pseudo.equals(jo.pseudo))
                    trouve = true;
            if (!trouve) lj.ajouteJoueur(jo);     
        }
        return lj;
    }
    
       public int getNbpartiesGagnees()
    {   int compt=0;
        for(int i=0; i<this.resultats.size(); i++)
          if (this.resultats.get(i)== 1)
             compt++; 
        return compt;
    }
    
	 public int getNbpartiesPerdues(){   
             int compt=0;
            for(int i=0; i<this.resultats.size(); i++)
              if (this.resultats.get(i)== -1)
                 compt++; 
            return compt;
        }
       public int getNbpartiesNul(){ 
           int compt=0;
            for(int i=0; i<this.resultats.size(); i++){
              if (this.resultats.get(i)== 0)
                 compt++; 
            }
            return compt;
       }
      public void ajoutPartieJoue(Joueur adv, int res) {
    // Résultat pour ce joueur
    adversaires.add(adv);
    resultats.add(res);
    if (niveau < 10) niveau++;

    
    int resInverse = -res;
    adv.adversaires.add(this);
    adv.resultats.add(resInverse);
    if (adv.niveau < 10) adv.niveau++;
}

           
@Override
public String toString() {
    String s = "Pseudo: " + this.pseudo + "\n";
    s += "Niveau: " + this.niveau + "\n";
    s += "Parties\n";
    
    for (int i = 0; i < getNba(); i++) {
        Joueur j = this.adversaires.get(i);
        int res = this.resultats.get(i);
        s += j.pseudo + " ";
        
        
        String resultat = "";
        switch (res) {
            case 1:
                resultat = "gagné";
                break;
            case -1:
                resultat = "perdu";
                break;
            case 0:
                resultat = "égalité";
                break;
        }
        
        s += resultat + "\n";
    }
    
  
    s += "\nTotal des parties jouées: " + getNba() + "\n";
    s += "Parties gagnées: " + getNbpartiesGagnees() + "\n";
    s += "Parties perdues: " + getNbpartiesPerdues() + "\n";
    s += "Parties nulles: " + getNbpartiesNul() + "\n";
    
    return s;
}

}
