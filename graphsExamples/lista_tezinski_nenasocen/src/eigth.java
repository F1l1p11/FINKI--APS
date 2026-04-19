import java.util.*;

public class eigth {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();
        List<String[]> list = new ArrayList<>();
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            String[] line = sc.nextLine().split(" ");
            graph.addVertex(line[0]);
            graph.addVertex(line[1]);
            list.add(line);
        }
        int m = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < m; i++) {
            String[] line = sc.nextLine().split(" ");
            graph.addEdge(line[0], line[1],Integer.parseInt(line[2]));
        }
        int number = graph.something(graph,list);
        System.out.println(number);
    }
}