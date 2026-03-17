public class Arc{
    Noeud source;
    Noeud cible;
    int poids;

    // Constructeur Arc \\

    public Arc(Noeud x, Noeud y, int p){
        this.source = x;
        this.cible = y;
        this.poids = p;
    }

    // Methode d'affichage ARC \\

    public String toString(){
        return "(Source de l'arc : " + source.id + ", cible de l'arc : " + cible.id + " et son poids : " + poids + ")";
    }
}