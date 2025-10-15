import java.io.*;
import java.util.*;

public class LireFormule {

    /**
     * Lit un fichier DIMACS 2-SAT et retourne la liste des clauses.
     * Chaque clause est représentée par un tableau de deux littéraux.
     */
    public static List<int[]> lireClauses(String nomFichier) throws IOException {
        List<int[]> clauses = new ArrayList<>();
        String ligne;
        try (BufferedReader br = new BufferedReader(new FileReader(nomFichier))) {
            while ((ligne = br.readLine()) != null) {
                if (ligne.startsWith("c") || ligne.startsWith("p") || ligne.trim().isEmpty()) {
                    continue;
                }
                String[] tokens = ligne.trim().split("\\s+");
                int l1 = Integer.parseInt(tokens[0]);
                int l2 = Integer.parseInt(tokens[1]);
                clauses.add(new int[]{l1, l2});
            }
        }
        return clauses;
    }

    /**
     * Convertit un entier en littéral lisible (ex: 1 -> x, -2 -> ¬y)
     */
    public static String litToVar(int lit) {
        String var = switch (Math.abs(lit)) {
            case 1 -> "x";
            case 2 -> "y";
            case 3 -> "z";
            default -> "v" + Math.abs(lit);
        };
        return (lit < 0) ? "¬" + var : var;
    }
}
