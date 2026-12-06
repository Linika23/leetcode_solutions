class Solution {
    public int countPaths(int n, int[][] roads) {

        int mod = 1_000_000_007;

        // 1. Create adjacency list
        ArrayList<ArrayList<long[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] road : roads) {
            int u = road[0];
            int v = road[1];
            int wt = road[2];

            adj.get(u).add(new long[]{v, wt});
            adj.get(v).add(new long[]{u, wt});
        }

        // 2. Distance and ways arrays
        long[] dist = new long[n];
        long[] ways = new long[n];

        Arrays.fill(dist, Long.MAX_VALUE);

        dist[0] = 0;
        ways[0] = 1;

        // 3. Min heap: {distance, node}
        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[0], b[0])
        );

        pq.add(new long[]{0, 0});

        // 4. Dijkstra
        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            long d = curr[0];
            int node = (int) curr[1];

            if (d > dist[node]) continue;

            for (long[] edge : adj.get(node)) {

                int adjNode = (int) edge[0];
                long wt = edge[1];

                long newDist = d + wt;

                // Case 1: Found a shorter path
                if (newDist < dist[adjNode]) {

                    dist[adjNode] = newDist;
                    ways[adjNode] = ways[node];

                    pq.add(new long[]{newDist, adjNode});
                }

                // Case 2: Found another shortest path
                else if (newDist == dist[adjNode]) {

                    ways[adjNode] =
                        (ways[adjNode] + ways[node]) % mod;
                }
            }
        }

        return (int) ways[n - 1];
    }
}