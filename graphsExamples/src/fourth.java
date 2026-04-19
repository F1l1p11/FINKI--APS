import java.util.*;

public class fourth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();
        List<String> list = new ArrayList<>();
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");
            list.add(data[0]);
            list.add(data[1]);
            graph.addVertex(data[0]);
            graph.addVertex(data[1]);
            graph.addEdge(data[0], data[1]);
        }
        int m = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < m; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");
            graph.removeEdge(data[0],data[1]);
        }
        int number =  graph.solutionFirst(graph);
        System.out.println(number);
    }
}
