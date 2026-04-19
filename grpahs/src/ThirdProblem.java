import java.util.*;

public class ThirdProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AdjacencyListGraph<Integer> graph = new AdjacencyListGraph<>();
        List<Integer> routers = new ArrayList<>();

        int n = sc.nextInt();
        int m = sc.nextInt();

        for (int i = 0; i < n; i++) {
            graph.addVertex(i);
            routers.add(i);
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph.addEdge(u, v);
        }

        int r = sc.nextInt();

        int count = graph.countRouters(graph, routers, r);
        System.out.println(count);
    }
}