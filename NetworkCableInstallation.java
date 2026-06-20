public class NetworkCableInstallation {

    static int[] parent;

    static int find(int x) {
        if (parent[x] == x)
            return x;
        return parent[x] = find(parent[x]);
    }

    static void union(int x, int y) {
        parent[find(x)] = find(y);
    }

    public static void main(String[] args) {

        int[][] edges = {
            {1, 2, 1},
            {1, 3, 2},
            {3, 4, 2},
            {0, 2, 3},
            {3, 5, 3},
            {0, 1, 4},
            {2, 3, 4},
            {4, 5, 6}
        };

        int n = 6;
        parent = new int[n];

        for (int i = 0; i < n; i++)
            parent[i] = i;

        // Sort edges by weight
        for (int i = 0; i < edges.length - 1; i++) {
            for (int j = i + 1; j < edges.length; j++) {
                if (edges[i][2] > edges[j][2]) {
                    int[] temp = edges[i];
                    edges[i] = edges[j];
                    edges[j] = temp;
                }
            }
        }

        int totalCost = 0;

        System.out.println("Edges in Minimum Spanning Tree:");

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            if (find(u) != find(v)) {
                union(u, v);
                totalCost += w;
                System.out.println(u + " - " + v + " : " + w);
            }
        }

        System.out.println("Total Installation Cost = " + totalCost);
    }
}