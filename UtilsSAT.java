import java.util.List;

public class UtilsSAT {

    /**
     * Convertit un littéral en index de sommet dans le graphe.
     * Exemple :
     *  1  -> 0 (x)
     * -1  -> 1 (¬x)
     *  2  -> 2 (y)
     * -2  -> 3 (¬y)
     *  3  -> 4 (z)
     * -3  -> 5 (¬z)
     */
    public static int litToIndex(int lit) {
        int var = Math.abs(lit) - 1;
        return (lit > 0) ? 2 * var : 2 * var + 1;
    }

    /** Donne l’index de l’opposé d’un sommet */
    public static int opposeIndex(int idx) {
        return idx ^ 1; // inverse le dernier bit
    }

    /** Convertit un index de sommet en littéral lisible */
    public static String indexToVar(int idx) {
        int var = idx / 2 + 1;
        boolean neg = (idx % 2 == 1);
        String name = switch (var) {
            case 1 -> "x";
            case 2 -> "y";
            case 3 -> "z";
            default -> "v" + var;
        };
        return neg ? "¬" + name : name;
    }

    /**
     * Construit le graphe des implications pour un problème 2-SAT
     */
    public static Graph<String> construireGraphe(List<int[]> clauses, int nbVars) {
        Graph<String> g = new Graph<>(2 * nbVars);
        for (int[] clause : clauses) {
            int idxL1 = litToIndex(clause[0]);
            int idxL2 = litToIndex(clause[1]);
            g.addArc(opposeIndex(idxL1), idxL2, "");
            g.addArc(opposeIndex(idxL2), idxL1, "");
        }
        return g;
    }
}
