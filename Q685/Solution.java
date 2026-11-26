package Q685;

import java.util.*;

class Solution {
    public int[] findRedundantDirectedConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            parent[i] = i;
        }

        int[] first = null;
        int[] second = null;

        int[] indegree = new int[n + 1];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            if (indegree[v] == 1) {
                first = new int[]{u, v};
                second = edge;
                break;
            }

            indegree[v]++;
        }

        for (int[] edge : edges) {
            if (edge == second) {
                continue;
            }

            int u = edge[0];
            int v = edge[1];

            int pu = find(parent, u);
            int pv = find(parent, v);

            if (pu == pv) {
                if (first == null) {
                    return edge;
                }
                return first;
            }

            parent[pu] = pv;
        }

        return second;
    }

    public int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }
}