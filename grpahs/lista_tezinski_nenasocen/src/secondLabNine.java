import java.util.*;

public class secondLabNine {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();
        List<String[]> pairs = new ArrayList<>();

        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            String line =  sc.nextLine();
            String[] data = line.split(" ");

            pairs.add(data);
            graph.addVertex(data[0]);
            graph.addVertex(data[1]);
        }

        int m = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");

            graph.addEdge(data[0], data[1],Integer.parseInt(data[2]));
        }

        int result = graph.MinimalPriceForTransforming(graph,pairs);
        System.out.println(result);
    }
}
