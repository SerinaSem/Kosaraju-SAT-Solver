import java.util.ArrayList;
import java.util.List;

public class MainSAT {
    public static void main(String[] args) throws Exception {
        // 1. Lire les clauses
        List<int[]> clauses = LireFormule.lireClauses("formule-random.txt");

        // 2. Construire le graphe des implications (3 variables : x,y,z)
        Graph<String> g = UtilsSAT.construireGraphe(clauses, 40);

        // 3. Afficher le graphe
        System.out.println("Graphe des implications:");
        System.out.println(g);

        // 4. Calculer les composantes fortement connexes
        List<List<Integer>> cfc = Kosaraju.trouverCFC(g);

        System.out.println("\nComposantes fortement connexes:");
        for (List<Integer> comp : cfc) {
            List<String> varsLisibles = new ArrayList<>();
            for (int idx : comp) {
                varsLisibles.add(UtilsSAT.indexToVar(idx));
            }
            System.out.println(varsLisibles);
        }

        // 5. Vérifier la satisfiabilité
        System.out.println("\nVérification de la formule:");
        if (SATSolver.estSatisfaisable(cfc)) {
            System.out.println("La formule est satisfaisable.");
        } else {
            System.out.println("La formule n'est pas satisfaisable.");
        }
    }
}

