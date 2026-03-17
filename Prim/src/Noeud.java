import java.util.LinkedList;

public class Noeud{
    int id;
    boolean visite; // indique si le noeud est déjà inclus dans l'arbre de recouvrement
    LinkedList<Arc> succ; // liste des arcs successeurs

    // Constructeur Noeud \\

    public Noeud(int id){
        this.id = id;
        this.visite = false;
        this.succ = new LinkedList<>();
    }

    // Vérifie si un noeud d'identifiant j est déjà successeur \\

    public boolean hasSuccesseur(int j){
        for (Arc a : succ){
            if (a.cible.id == j){
                return true;
            }
        }
        return false;
    }

    // Ajoute un successeur si le successeur n'existe pas \\

    public void addSuccesseur(Arc a){
        if (!hasSuccesseur(a.cible.id)){
            succ.add(a);
        }
    }

    // Methode d'affichage du noeud et ses successeurs avec leur poids \\

    public String toString(){
        String s = "Noeud source : " + id + " = ";
        for (Arc a : succ){
            s += "(cible : " + a.cible.id + ", poids : " + a.poids + ") ";
        }
        return s;
    }
}

