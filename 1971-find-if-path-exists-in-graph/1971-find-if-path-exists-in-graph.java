class Solution {
    static class Edge {
        int src;
        int dest;

        Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    static void createGraph(ArrayList<Edge>[] graph, int[][] edges) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < edges.length; i++) {
            int src = edges[i][0];
            int dest = edges[i][1];

            graph[src].add(new Edge(src, dest));
            graph[dest].add(new Edge(dest, src));
        }
    }

    public static boolean hasPath(ArrayList<Edge>[] graph,
                                  int src, int dest, boolean vis[]) {
        // Base Case
        if (src == dest) {
            return true;
        }

        vis[src] = true;

        for (int i = 0; i < graph[src].size(); i++) {
            Edge e = graph[src].get(i);

            if (!vis[e.dest] && hasPath(graph, e.dest, dest, vis)) {
                return true;
            }
        }

        return false;
    }

    public boolean validPath(int n, int[][] edges,
                             int source, int destination) {

        ArrayList<Edge>[] graph = new ArrayList[n];

        createGraph(graph, edges);

        return hasPath(graph, source, destination, new boolean[n]);
    }
}