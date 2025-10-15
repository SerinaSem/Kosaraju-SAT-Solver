import java.util.*;

public class Kosaraju {

    /** DFS sur le graphe original pour remplir la pile selon l'ordre de sortie */
    private static void dfs1(int u, boolean[] visited, Stack<Integer> pile, Graph<String> g) {
        visited[u] = true;
        for (int v : g.successors(u)) {
            if (!visited[v]) {
                dfs1(v, visited, pile, g);
            }
        }
        pile.push(u); // on empile le sommet quand tout est fini
    }

    /** DFS sur le graphe transposé pour extraire une composante */
    private static void dfs2(int u, boolean[] visited, List<Integer> comp, Graph<String> gt) {
        visited[u] = true;
        comp.add(u);
        for (int v : gt.successors(u)) {
            if (!visited[v]) {
                dfs2(v, visited, comp, gt);
            }
        }
    }

    /**
     * Algorithme de Kosaraju : trouve les composantes fortement connexes (CFC)
     * @param g graphe orienté
     * @return une liste de composantes, chaque composante est une liste de sommets (indices)
     */
    public static List<List<Integer>> trouverCFC(Graph<String> g) {
        int n = g.order();
        boolean[] visited = new boolean[n];
        Stack<Integer> pile = new Stack<>();

        // Étape 1 : DFS sur G pour l'ordre de sortie
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs1(i, visited, pile, g);
            }
        }

        // Étape 2 : graphe transposé
        Graph<String> gt = g.transpose();

        // Étape 3 : DFS sur Gt dans l'ordre de la pile
        Arrays.fill(visited, false);
        List<List<Integer>> cfc = new ArrayList<>();

        while (!pile.isEmpty()) {
            int u = pile.pop();
            if (!visited[u]) {
                List<Integer> comp = new ArrayList<>();
                dfs2(u, visited, comp, gt);
                cfc.add(comp);
            }
        }
        return cfc;
    }
}
