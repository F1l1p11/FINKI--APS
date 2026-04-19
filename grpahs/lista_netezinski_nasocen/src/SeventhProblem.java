import java.util.*;

public class SeventhProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();
        Map<String, Integer> duration = new HashMap<>();

        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");
            String name = data[0];
            int value =  Integer.parseInt(data[1]);
            graph.addVertex(name);
            duration.put(name, value);
        }

        int m  = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");
            graph.addEdge(data[0], data[1]);
        }

        int result = graph.MinimalTimeForExecution(graph,duration);
        System.out.println(result);
    }
}
