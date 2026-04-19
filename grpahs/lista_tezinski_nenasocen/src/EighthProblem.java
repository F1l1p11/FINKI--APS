import java.util.*;

public class EighthProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();
        List<String[]> materials = new ArrayList<>();

        int n = Integer.parseInt(sc.nextLine());

        for  (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] pair = line.split(" ");
            materials.add(pair);

            graph.addVertex(pair[0]);
            graph.addVertex(pair[1]);
        }

        int m = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < m; i++) {
            String[] trans = sc.nextLine().split(" ");
            String from = trans[0];
            String to = trans[1];
            int cost = Integer.parseInt(trans[2]);
            graph.addEdge(from, to, cost);
        }

        int totalCost = graph.minimumTotalTransformationCost(materials);
        System.out.println(totalCost);
    }
}
