import java.util.LinkedList;
import java.util.HashMap;

public class Graphe{
    LinkedList<Noeud> noeuds; // liste de tous les noeuds
    HashMap<Integer, Noeud> hmap; // accès rapide aux noeuds par identifiant (grâce au HashMap vu en fin de TD)

    // Constructeur d'un graphe vide \\

    public Graphe(){
        noeuds = new LinkedList<>();
        hmap = new HashMap<>();
    }

    // Methode qui ajoute un noeud si il n'existe pas déjà \\

    public void addNoeud(int n){
        if (!hmap.containsKey(n)){
            Noeud node = new Noeud(n);
            noeuds.add(node);
            hmap.put(n, node);
        }
    }

    // Methode qui retourne le noeud d'identifiant "n" ou "null" s'il n'existe pas \\

    public Noeud getNoeud(int n){
        return hmap.get(n);
    }

    // Methode qui ajoute un arc entre deux noeuds existants \\

    public void addArc(int x, int y, int p){
        Noeud nx = getNoeud(x);
        Noeud ny = getNoeud(y);
        if (nx == null || ny == null)
            return;
        if (!nx.hasSuccesseur(y)){
            Arc a = new Arc(nx, ny, p);
            nx.addSuccesseur(a);
            Arc b = new Arc(ny, nx, p);
            ny.addSuccesseur(b);
        }
    }

    // Methode qui affiche le graphe complet \\

    public String toString(){
        String s = "";
        for (Noeud n : noeuds){
            s += n.toString() + "\n";
        }
        return s;
    }

    // Début Algorithme de Prim \

    public LinkedList<Arc> prim() {
    LinkedList<Arc> arbre = new LinkedList<>();
    LinkedList<Arc> candidats = new LinkedList<>();
    Noeud nouveau;
    if (noeuds.isEmpty()) {
        return arbre;
    }

    // Réinitialiser les visites (il n'y avais pas) \
    for (Noeud n : noeuds) {
        n.visite = false;
    }

    Noeud start = noeuds.getFirst();
    start.visite = true;
    candidats.addAll(start.succ);

    while (!candidats.isEmpty()) {
        Arc min = candidats.getFirst();
        for (Arc a : candidats) {
            if (a.poids < min.poids) {
                min = a;
            }
        }

        candidats.remove(min);
        nouveau = min.cible;

        // Si sommet déja visité, on ignore l'arc \
        if (nouveau.visite) {
            continue;
        }

        // On ajoute l'arc à l'arbre de recouvrement (Je n'ai rien modif, juste deplacé) \
        arbre.add(min);
        nouveau.visite = true;

        for (Arc a : nouveau.succ) {
            if (!a.cible.visite) {
                candidats.add(a);
            }
        }
    }

    return arbre;
}
}

