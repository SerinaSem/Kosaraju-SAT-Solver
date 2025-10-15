import java.util.*;

public class SATSolver {

    /**
     * Vérifie si la formule est satisfaisable
     * en testant si une composante fortement connexe
     * contient un littéral et son opposé.
     *
     * @param cfc liste des composantes fortement connexes (chaque composante = liste d’indices)
     * @return true si satisfaisable, false sinon
     */
    public static boolean estSatisfaisable(List<List<Integer>> cfc) {
        for (List<Integer> comp : cfc) {
            Set<Integer> ensemble = new HashSet<>(comp);
            for (int u : comp) {
                int oppose = u ^ 1; // inverse du littéral (x=0 <-> ¬x=1, y=2 <-> ¬y=3, etc.)
                if (ensemble.contains(oppose)) {
                    return false; // contradiction détectée
                }
            }
        }
        return true; // aucune contradiction trouvée
    }
}
