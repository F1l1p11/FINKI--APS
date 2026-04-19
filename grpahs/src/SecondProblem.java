import java.util.*;

public class SecondProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();
        List<String> objects = new ArrayList<>();

        int n =  sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            String obj = sc.nextLine();
            objects.add(obj);
            graph.addVertex(obj);
        }

        int m = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String line =  sc.nextLine();
            String[] data =  line.split(" ");

            graph.addEdge(data[0], data[1]);
        }

        int count = graph.countCities(graph,objects);
        System.out.println(count);
    }
}
