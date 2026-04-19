import java.util.*;


public class LabFromHome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        AdjacencyListGraph<Integer> graph = new AdjacencyListGraph<>();

        for (int i = 0; i < n; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph.addEdge(u, v);
        }

        int startVertex = sc.nextInt();
        int targetSum = sc.nextInt();

        int result = graph.countPaths(graph, startVertex, targetSum);
        System.out.println(result);
    }
}
