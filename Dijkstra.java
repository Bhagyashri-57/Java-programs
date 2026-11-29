
import java.util.Arrays;

public class Dijkstra {

    static final int INF = 999999;

    static void dijkstra(int[][] graph, int source, int n) {

        int[] distance = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(distance, INF);

        distance[source] = 0;

        for (int count = 0; count < n - 1; count++) {

            int u = -1;
            int min = INF;

            for (int i = 0; i < n; i++) {
                if (!visited[i] && distance[i] < min) {
                    min = distance[i];
                    u = i;
                }
            }

            if (u == -1)
                break;

            visited[u] = true;

            for (int v = 0; v < n; v++) {

                if (!visited[v] &&
                    graph[u][v] != 0 &&
                    distance[u] != INF &&
                    distance[u] + graph[u][v] < distance[v]) {

                    distance[v] = distance[u] + graph[u][v];
                }
            }
        }

        System.out.println("Shortest distances from source " + source + ":");

        for (int i = 0; i < n; i++) {
            if (distance[i] == INF) {
                System.out.println("Vertex " + i + " : Unreachable");
            } else {
                System.out.println("Vertex " + i + " : " + distance[i]);
            }
        }
    }

    public static void main(String[] args) {

        int n = 5;

        int[][] graph = {
            {0, 10, 0, 30, 100},
            {10, 0, 50, 0, 0},
            {0, 50, 0, 20, 10},
            {30, 0, 20, 0, 60},
            {100, 0, 10, 60, 0}
        };

        dijkstra(graph, 0, n);
    }
}
