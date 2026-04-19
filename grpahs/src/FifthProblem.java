import java.util.*;

public class FifthProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdjacencyListGraph<Integer> graph = new AdjacencyListGraph<>();

        int M =  sc.nextInt();

        for (int i = 0; i < M; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph.addEdge(u, v);
        }

        int V = sc.nextInt();
        int N = sc.nextInt();

        int result = graph.countPaths(graph, V, N);
        System.out.println(result);
    }
}
