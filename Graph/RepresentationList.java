package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class graph {

    int vertex;
    ArrayList<ArrayList<Integer>> adj;

    graph(int v) {
        this.vertex = v;
        adj = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
    }

    void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u); // Undirected Graph
    }

    void printGraph() {
        for (int i = 0; i < vertex; i++) {
            System.out.print(i + " -> ");
            for (Integer j : adj.get(i)) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // BFS Traversal
    void bfs(int start) {

        boolean[] vis = new boolean[vertex];
        Queue<Integer> q = new LinkedList<>();

        q.offer(start);
        vis[start] = true;

        while (!q.isEmpty()) {

            int node = q.poll();
            System.out.print(node + " ");

            for (Integer neighbour : adj.get(node)) {

                if (!vis[neighbour]) {
                    vis[neighbour] = true;
                    q.offer(neighbour);
                }
            }
        }
    }

    public ArrayList<Integer> dfs(int start) {
        ArrayList<Integer> ans = new ArrayList<>();
        boolean[] vis = new boolean[vertex];

        dfsHelper(start, vis, ans);

        return ans;
    }

    private void dfsHelper(int node, boolean[] vis, ArrayList<Integer> ans) {

        vis[node] = true;
        ans.add(node);

        for (int nei : adj.get(node)) {
            if (!vis[nei]) {
                dfsHelper(nei, vis, ans);
            }
        }
    }

}

public class RepresentationList {

    public static void main(String[] args) {

        graph g = new graph(4);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 2);
        g.addEdge(2, 3);

        g.printGraph();

        System.out.print("BFS: ");
        g.bfs(0);
        System.out.println();
        System.out.print("DFS: ");
        System.out.println(g.dfs(0));
    }
}
