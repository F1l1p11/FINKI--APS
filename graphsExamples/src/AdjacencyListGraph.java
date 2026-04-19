import java.util.*;
import java.util.Map.Entry;

public class AdjacencyListGraph<T> {
    private Map<T, Set<T>> adjacencyList;

    public AdjacencyListGraph() {
        this.adjacencyList = new HashMap<>();
    }

    // Add a vertex to the graph
    public void addVertex(T vertex) {
        if (!adjacencyList.containsKey(vertex)) {
            adjacencyList.put(vertex, new HashSet<>());
        }
    }

    // Remove a vertex from the graph
    public void removeVertex(T vertex) {
        // Remove the vertex from all adjacency lists
        for (Set<T> neighbors : adjacencyList.values()) {
            neighbors.remove(vertex);
        }
        // Remove the vertex's own entry in the adjacency list
        adjacencyList.remove(vertex);
    }

    // Add an edge to the graph
    public void addEdge(T source, T destination) {
        addVertex(source);
        addVertex(destination);

        adjacencyList.get(source).add(destination);
        adjacencyList.get(destination).add(source); // for undirected graph
    }

    // Remove an edge from the graph
    public void removeEdge(T source, T destination) {
        if (adjacencyList.containsKey(source)) {
            adjacencyList.get(source).remove(destination);
        }
        if (adjacencyList.containsKey(destination)) {
            adjacencyList.get(destination).remove(source); // for undirected graph
        }
    }

    // Get all neighbors of a vertex
    public Set<T> getNeighbors(T vertex) {
        return adjacencyList.getOrDefault(vertex, new HashSet<>());
    }

    public void DFS(T startVertex) {
        Set<T> visited = new HashSet<>();
        DFSUtil(startVertex, visited);
    }

    private void DFSUtil(T vertex, Set<T> visited) {
        // Mark the current node as visited and print it
        visited.add(vertex);
        System.out.print(vertex + " ");

        // Recur for all the vertices adjacent to this vertex
        for (T neighbor : getNeighbors(vertex)) {
            if (!visited.contains(neighbor)) {
                DFSUtil(neighbor, visited);
            }
        }
    }


    public void DFSNonRecursive(T startVertex) {
        Set<T> visited = new HashSet<>();
        Stack<T> stack = new Stack<>();

        stack.push(startVertex);
        while (!stack.isEmpty()) {
            T vertex = stack.pop();
            if (!visited.contains(vertex)) {
                visited.add(vertex);
                System.out.print(vertex + " ");
                for (T neighbor : getNeighbors(vertex)) {
                    if (!visited.contains(neighbor)) {
                        stack.push(neighbor);
                    }
                }
            }
        }
    }

    public void BFS(T startVertex) {
        Set<T> visited = new HashSet<>();
        Queue<T> queue = new LinkedList<>();

        visited.add(startVertex);
        queue.add(startVertex);

        while (!queue.isEmpty()) {
            T vertex = queue.poll();
            System.out.print(vertex + " ");

            for (T neighbor : getNeighbors(vertex)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    public int shortestPath(T startVertex, T endVertex) {
        Set<T> visited = new HashSet<>();
        Queue<T> queue = new LinkedList<>();

        visited.add(startVertex);
        queue.add(startVertex);
        int elementsAtLevel;
        int level = 0;

        while (!queue.isEmpty()) {
            elementsAtLevel = queue.size();
            while (elementsAtLevel > 0) {
                T vertex = queue.poll();
                if (vertex.equals(endVertex))
                    return level;

                for (T neighbor : getNeighbors(vertex)) {
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        queue.add(neighbor);
                    }
                }
                elementsAtLevel--;
            }
            level++;
        }
        return -1;
    }

    public void pathsOfLengthN(T startVertex, int goalLength) {
        Set<T> visited = new HashSet<>();
        ArrayList<T> startPath = new ArrayList<>();
        startPath.add(startVertex);
        pathsOfLengthNUtil(startVertex, goalLength, visited, startPath);
    }

    private void pathsOfLengthNUtil(T vertex, int goalLength, Set<T> visited, List<T> currentPath) {
        if (currentPath.size()==goalLength+1) {
            System.out.println(currentPath);
            return;
        }
        visited.add(vertex);
        for (T neighbor : getNeighbors(vertex)) {
            if (!visited.contains(neighbor)) {
                currentPath.add(neighbor);
                pathsOfLengthNUtil(neighbor, goalLength, visited, currentPath);
                currentPath.remove(neighbor);
            }
        }
        visited.remove(vertex);
    }


    public void findPath(T startVertex, T endVertex) {
        Set<T> visited = new HashSet<>();
        Stack<T> invertedPath = new Stack<>();
        visited.add(startVertex);
        invertedPath.push(startVertex);

        while(!invertedPath.isEmpty() && !invertedPath.peek().equals(endVertex)) {
            T currentVertex = invertedPath.peek();
            T tmp = currentVertex;

            for(T vertex : getNeighbors(currentVertex)) {
                tmp = vertex;
                if(!visited.contains(vertex)) {
                    break;
                }
            }

            if(!visited.contains(tmp)) {
                visited.add(tmp);
                invertedPath.push(tmp);
            }
            else {
                invertedPath.pop();
            }
        }

        Stack<T> path = new Stack<>();
        while(!invertedPath.isEmpty()) {
            path.push(invertedPath.pop());
        }
        while(!path.isEmpty()) {
            System.out.println(path.pop());
        }
    }

    @Override
    public String toString() {
        String ret = new String();
        for (Entry<T, Set<T>> vertex : adjacencyList.entrySet())
            ret += vertex.getKey() + ": " + vertex.getValue() + "\n";
        return ret;
    }


    //Solutions

    int solutionFirst (AdjacencyListGraph<String> graph) {
        Set<String> visited = new HashSet<>();
        int count = 0;

        for (String vertex : graph.adjacencyList.keySet()) {
            if (!visited.contains(vertex)) {
                dfs (graph,vertex,visited);
                count++;
            }
        }

        return count;
    }
    void dfs (AdjacencyListGraph<String> graph, String vertex, Set<String> visited) {
        Stack<String> stack = new Stack<>();
        stack.push(vertex);
        visited.add(vertex);

        while (!stack.isEmpty()) {
            String current =  stack.pop();

            for (String neighbour : graph.getNeighbors(current)) {
                if (!visited.contains(neighbour)) {
                    visited.add(neighbour);
                    stack.push(neighbour);
                }
            }
        }
    }

    int solutionThird (AdjacencyListGraph<Integer> graph, List<Integer> list, int failedRouter) {
        Set<Integer> visited = new HashSet<>();
        int count = 0;

        for (Integer vertex : list) {
            if (!visited.contains(vertex)) {
                if (vertex.equals(failedRouter)) continue;
                dfsRouter (graph,visited,vertex,failedRouter);
                count++;
            }
        }

        return count;
    }
    void dfsRouter (AdjacencyListGraph<Integer> graph, Set<Integer> visited, Integer vertex, Integer failedRouter) {
        Stack<Integer> stack = new Stack<>();
        stack.push(vertex);
        visited.add(vertex);
        while (!stack.isEmpty()) {
            Integer current = stack.pop();
            for (Integer neighbour : graph.getNeighbors(current)) {
                if (neighbour.equals(failedRouter)) continue;
                if (!visited.contains(neighbour)) {
                    visited.add(neighbour);
                    stack.push(neighbour);
                }
            }
        }
    }

    int solutionFifth (AdjacencyListGraph<Integer> graph, Integer start, Integer sum) {
        int count = dfsSum(graph,start,start,sum);

        return count;
    }

    int dfsSum (AdjacencyListGraph<Integer> graph, Integer start, Integer currentSum, Integer sum) {
        if (currentSum == sum) {
            return 1;
        }

        if (currentSum > sum) {
            return 0;
        }
        int count = 0;

        for (Integer neighbor : graph.getNeighbors(start)) {
            count += dfsSum(graph, neighbor, currentSum + neighbor, sum);
        }

        return count;
    }

    public String solution (AdjacencyListGraph<String> graph, List<String> vertices) {
        int distance = Integer.MAX_VALUE;
        String result = "";
        for (String vertex : graph.adjacencyList.keySet()) {
            int tempDistance = 0;
            for (String inner : graph.adjacencyList.keySet()) {
                if (!vertex.equals(inner)) {
                    if (graph.shortestPath(vertex,inner) == -1) {
                        return "-1";
                    } else if (graph.shortestPath(vertex,inner) > tempDistance) {
                        tempDistance = graph.shortestPath(vertex,inner);
                    }
                }
            }
            if (tempDistance < distance) {
                distance = tempDistance;
                result = vertex;
            } else if (tempDistance == distance) {
                if (result.compareTo(vertex) > 0) {
                    result = vertex;
                }
            }
        }
        return result;
    }
}