import java.util.*;

public class TwelfthProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdjacencyListGraph<Integer> graph = new AdjacencyListGraph<>();

        int N = sc.nextInt(); // number of ponds
        int U = sc.nextInt(); // number of rivers
        sc.nextLine();

        // Add ponds as vertices
        for (int i = 0; i < N; i++) {
            graph.addVertex(i);
        }

        // Add rivers (directed edges)
        for (int i = 0; i < U; i++) {
            int from = sc.nextInt();
            int to = sc.nextInt();
            graph.addEdge(from, to); // directed edge
        }

        int L = sc.nextInt(); // pond where fish are released

        int reachable = graph.countReachablePonds(L);
        System.out.println(reachable);
    }
}