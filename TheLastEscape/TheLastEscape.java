import java.util.*;

public class TheLastEscape {
    static int n, m, timer;
    static long[] cost;

    static ArrayList<Integer>[] g;
    static int[] from, to;
    static int[] tin, low, parentEdge;
    static boolean[] bridge;

    static void dfs(int u, int pe) {
        tin[u] = low[u] = ++timer;

        for (int e : g[u]) {
            if (e == pe) continue;

            int v = (from[e] == u) ? to[e] : from[e];

            if (tin[v] == 0) {
                dfs(v, e);
                low[u] = Math.min(low[u], low[v]);

                if (low[v] > tin[u]) {
                    bridge[e] = true;
                }
            } else {
                low[u] = Math.min(low[u], tin[v]);
            }
        }
    }

    static long solve() {
        tin = new int[n];
        low = new int[n];
        bridge = new boolean[m];

        for (int i = 0; i < n; i++) {
            if (tin[i] == 0) {
                dfs(i, -1);
            }
        }

        int[] comp = new int[n];
        Arrays.fill(comp, -1);

        long[] minCost = new long[n];
        int compCnt = 0;

        // Finding components after removing all bridges
        for (int i = 0; i < n; i++) {
            if (comp[i] != -1) continue;

            Stack<Integer> st = new Stack<>();
            st.push(i);
            comp[i] = compCnt;
            minCost[compCnt] = cost[i];

            while (!st.empty()) {
                int u = st.pop();

                minCost[compCnt] = Math.min(minCost[compCnt], cost[u]);

                for (int e : g[u]) {
                    if (bridge[e]) continue;

                    int v = (from[e] == u) ? to[e] : from[e];

                    if (comp[v] == -1) {
                        comp[v] = compCnt;
                        st.push(v);
                    }
                }
            }

            compCnt++;
        }

        // Already connected and bridge-free
        if (compCnt == 1) return 0;

        int[] degree = new int[compCnt];

        for (int e = 0; e < m; e++) {
            if (!bridge[e]) continue;

            degree[comp[from[e]]]++;
            degree[comp[to[e]]]++;
        }

        long ans = 0;
        long extraCost = Long.MAX_VALUE;
        int leaves = 0;

        for (int i = 0; i < compCnt; i++) {
            extraCost = Math.min(extraCost, minCost[i]);

            if (degree[i] == 1) {
                ans += minCost[i];
                leaves++;
            } else if (degree[i] == 0) {
                // Isolated bridge-tree component needs two connections
                ans += 2 * minCost[i];
                leaves += 2;
            }
        }

        if (leaves % 2 == 1) {
            ans += extraCost;
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();

        cost = new long[n];

        for (int i = 0; i < n; i++) {
            cost[i] = sc.nextLong();
        }

        g = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            g[i] = new ArrayList<>();
        }

        from = new int[m];
        to = new int[m];

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt() - 1;
            int v = sc.nextInt() - 1;

            from[i] = u;
            to[i] = v;

            g[u].add(i);
            g[v].add(i);
        }

        System.out.println(solve());
        sc.close();
    }
}
