import java.util.*;

public class twelfth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdjacencyListGraph<Integer> graph = new AdjacencyListGraph<>();

        int n =  sc.nextInt();
        int m =   sc.nextInt();
        for (int i = 0; i < n; i++) {
            graph.addVertex(i);
        }
        for (int i = 0; i < m; i++) {
            int first =  sc.nextInt();
            int second =  sc.nextInt();
            graph.addEdge(first,second);
        }
        int pond =  sc.nextInt();
        int number = graph.solution(graph,pond);
        System.out.println(number);
    }
}
