
import java.util.ArrayList;
import javax.swing.ImageIcon;


public class LesParties {
     private ArrayList<Partie> lstp;

 public LesParties(){
 this.lstp = new ArrayList<>();
 }

 public Partie getPartie(int i){return lstp.get(i);}
 public int getIndicePartie(Partie p){return this.lstp.indexOf(p);}
 public int getNbPartie() {return this.lstp.size();}
 public void ajoutePartie(Partie p) {this.lstp.add(p);}

 // toutes les parties jouées par le joueur de pseudo p (liste vide si aucune)
 public LesParties rechPartie(String p) {
 LesParties lp=new LesParties();
 for (int i=0; i<lstp.size();i++)
    if (lstp.get(i).getJ1().getPseudo().equals(p) || getPartie(i).getJ2().getPseudo().equals(p))
        lp.ajoutePartie(lstp.get(i));
 return lp;
 }
 public String toString(){
 String s = "";
 for(int i = 0; i < lstp.size(); i++)
 s += "Parties " + i + "{" + lstp.get(i).toString() + "}\n";
 return s;
}
}