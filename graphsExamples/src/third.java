import java.util.*;

public class third {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdjacencyListGraph<Integer> graph = new AdjacencyListGraph<>();
        List<Integer> list = new ArrayList<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            list.add(i);
            graph.addVertex(i);
        }
        int m = sc.nextInt();
        for (int i = 0; i < m; i++) {
            graph.addEdge(sc.nextInt(), sc.nextInt());
        }
        int failedRouter = sc.nextInt();
        int number = graph.solutionThird(graph, list, failedRouter);
        System.out.println(number);
    }
}
