public class Main {
    // Quelques tests pour vérifier que tout fonctionne \\
    public static void main(String[] args) {
        // Création graphe \\
        Graphe g = new Graphe();
        g.addNoeud(1);
        g.addNoeud(2);
        g.addNoeud(3);
        g.addNoeud(4);
        g.addArc(1,2,4);
        g.addArc(1,3,2);
        g.addArc(2,3,1);
        g.addArc(2,4,5);
        g.addArc(3,4,8);
        System.out.println("Graphe :");
        System.out.println(g);
        System.out.println("Prim :");
        // Calcul et affichage de l'arbre couvrant minimal du graphe g \\
        for (Arc a : g.prim()) {
            System.out.println(a);
        }
    }
}
