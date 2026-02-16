import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GraphAdjList {
    private List<List<Integer>> adjList;
    private int numVertices;

    // Constructor
    public GraphAdjList(int numVertices) {
        this.numVertices = numVertices;
        adjList = new ArrayList<>();

        // Initialize empty lists for each vertex
        for (int i = 0; i < numVertices; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    // Add a directed edge
    public void addEdge(int from, int to) {
        adjList.get(from).add(to);
    }

    // Print the adjacency list
    public void printGraph() {
        System.out.println("Adjacency List:");
        for (int i = 0; i < numVertices; i++) {
            System.out.print(i + " -> ");
            for (int neighbor : adjList.get(i)) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int vertices = sc.nextInt();
        GraphAdjList graph = new GraphAdjList(vertices);

        System.out.print("Enter number of edges: ");
        int edges = sc.nextInt();

        System.out.println("Enter directed edges (format: from to):");
        for (int i = 0; i < edges; i++) {
            int from = sc.nextInt();
            int to = sc.nextInt();
            graph.addEdge(from, to);
        }

        graph.printGraph();

        sc.close();
    }
}
