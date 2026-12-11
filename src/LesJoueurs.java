
import java.util.ArrayList;
import javax.swing.ImageIcon;

class LesJoueurs {
    private ArrayList<Joueur> lstj;
    
    public LesJoueurs(){
        this.lstj= new ArrayList<Joueur>();
    }
    public Joueur getJoueur(int i){
        return this.lstj.get(i);
    }
    public int getIndiceJoueur(Joueur j){
        return this.lstj.indexOf(j);
    }
    public int getNbJoueurs(){
        return this.lstj.size();
    }
    public void ajouteJoueur(Joueur j){
        this.lstj.add(j);
    }
    public Joueur rechJoueur(String p){
        for(int i=0;i<getNbJoueurs();i++)
            if(this.lstj.get(i).getPseudo().equals(p))
                return this.lstj.get(i);
        return null;
    }
    public void supprimeJoueur(Joueur j){
        int ind= getIndiceJoueur(j);
        if(ind!=-1)
            this.lstj.remove(ind);
    }
    public LesJoueurs getJoueursNiveau(int niv){
        LesJoueurs lj= new LesJoueurs();
        for(int i=0;i<this.lstj.size();i++)
            if(this.lstj.get(i).getNiveau()==niv)
                lj.ajouteJoueur(this.lstj.get(i));
        return lj;
    }
    
public void creationJoueursTest(LesParties lp) {
    
    Joueur jm = new Joueur("Mario"); // expert
    jm.setPhoto(new ImageIcon(getClass().getResource("/Img/mario.png")));

    Joueur js = new Joueur("Sonic");
    js.setPhoto(new ImageIcon(getClass().getResource("/Img/sonic.png")));

    Partie p;

    // le constructeur de Partie enregistre déjà le résultat chez les deux joueurs
    // (il ne faut pas rappeler ajoutPartieJoue, sinon chaque partie est comptée plusieurs fois)
    p = new Partie(jm, js, 10, 1); // Mario gagne
    lp.ajoutePartie(p);

    p = new Partie(jm, js, 12, 1); // Mario gagne
    lp.ajoutePartie(p);

    p = new Partie(jm, js, 14, 1); // Mario gagne
    lp.ajoutePartie(p);

    p = new Partie(js, jm, 15, 1); // Sonic (j1 de cette partie) gagne
    lp.ajoutePartie(p);

    
    this.ajouteJoueur(jm);
    this.ajouteJoueur(js);
}

                                    
    
    @Override
    public String toString(){
        String s="";
        for(int i=0;i<this.lstj.size();i++){
            s+="\nJoueur:"+(i+1)+"\n";
            s+=this.lstj.get(i).toString();
        }
        return s;
    }
    
    
    
}
