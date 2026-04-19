import java.util.*;

public class FourthProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();
        List<String> cities = new ArrayList<>();

        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] data =  line.split(" ");

            graph.addVertex(data[0]);
            graph.addVertex(data[1]);

            if (!cities.contains(data[0])) {
                cities.add(data[0]);
            }
            if (!cities.contains(data[1])) {
                cities.add(data[1]);
            }

            graph.addEdge(data[0], data[1]);
        }

        int m = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String line = sc.nextLine();
            String[] data =  line.split(" ");

            graph.removeEdge(data[0], data[1]);
        }

        int count = graph.countCities(graph, cities);
        System.out.println(count);
    }
}
