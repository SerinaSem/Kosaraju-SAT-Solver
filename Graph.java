import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Graph<Label> {

    private class Edge {
        public int source;
        public int destination;
        public Label label;

        public Edge(int from, int to, Label label) {
            this.source = from;
            this.destination = to;
            this.label = label;
        }
    }

    private final int cardinal;
    private final ArrayList<LinkedList<Edge>> incidency;


    public Graph(int size) {
        cardinal = size;
        incidency = new ArrayList<>(size + 1);
        for (int i = 0; i < cardinal; i++) {
            incidency.add(i, new LinkedList<>());
        }
    }

    public int order() {
        return cardinal;
    }

    public void addArc(int source, int dest, Label label) {
        incidency.get(source).addLast(new Edge(source,dest,label));
    }

    @Override
    public String toString() {
        String result = "";
        result += cardinal + "\n";
        for (int i = 0; i<cardinal;i++) {
            for (Edge e : incidency.get(i)) {
                result+=e.source + " " + e.destination + " "
                        + e.label.toString() + "\n";
            }
        }
        return result;
    }

    /* code ajouté a la classe graphe */

    // Retourne les successeurs d’un sommet
    public List<Integer> successors(int u) {
        List<Integer> res = new ArrayList<>();
        for (Edge e : incidency.get(u)) {
            res.add(e.destination);
        }
        return res;
    }

    // Retourne le graphe transposé
    public Graph<Label> transpose() {
        Graph<Label> gt = new Graph<>(cardinal);
        for (int i = 0; i < cardinal; i++) {
            for (Edge e : incidency.get(i)) {
                gt.addArc(e.destination, e.source, e.label);
            }
        }
        return gt;
    }

}
