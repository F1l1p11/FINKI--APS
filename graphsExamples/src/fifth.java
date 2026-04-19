import java.util.*;

public class fifth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdjacencyListGraph<Integer> graph = new AdjacencyListGraph<>();

        int n =  sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            int first =  sc.nextInt();
            int second =  sc.nextInt();
            graph.addVertex(first);
            graph.addVertex(second);
            graph.addEdge(first, second);
        }
        int m =  sc.nextInt();
        int sum = sc.nextInt();
        int number = graph.solutionFifth(graph,m,sum);
        System.out.println(number);
    }
}
