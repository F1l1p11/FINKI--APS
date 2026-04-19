import java.util.*;

public class lab9third {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();

        int n =  sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            String line =  sc.nextLine();
            graph.addVertex(line);
        }

        int m = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String line =  sc.nextLine();
            String[] data = line.split(" ");
            graph.addEdge(data[0], data[1]);
        }

        String result = graph.solutionFirst(graph);
        System.out.println(result);
    }
}
