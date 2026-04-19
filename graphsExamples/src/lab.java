import java.util.*;

public class lab {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();
        List<String> vertices = new ArrayList<>();
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            String input = sc.nextLine();
            graph.addVertex(input);
            vertices.add(input);
        }
        int m = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < m; i++) {
            String input = sc.nextLine();
            String[] data = input.split(" ");
            graph.addEdge(data[0],data[1]);
        }
        String res = graph.solution(graph,vertices);
        System.out.println(res);
    }
}
