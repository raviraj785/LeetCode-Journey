class Solution {
    static class Edge {
        int src;
        int dest;

        Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    public boolean validPath(int n, int[][] edges, 
                             int source, int destination) {

        ArrayList<Edge>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        // Create Undirected Graph
        for (int i = 0; i < edges.length; i++) {
            int s = edges[i][0];
            int d = edges[i][1];

            graph[s].add(new Edge(s, d));
            graph[d].add(new Edge(d, s));
        }

        boolean[] vis = new boolean[n];

        return dfs(graph, source, destination, vis);
    }

    static boolean dfs(ArrayList<Edge>[] graph, 
                       int curr, int dest, boolean[] vis) {

        if (curr == dest) {
            return true;
        }

        vis[curr] = true;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);

            if (!vis[e.dest]) {
                if (dfs(graph, e.dest, dest, vis)) {
                    return true;
                }
            }
        }

        return false;
    }
}