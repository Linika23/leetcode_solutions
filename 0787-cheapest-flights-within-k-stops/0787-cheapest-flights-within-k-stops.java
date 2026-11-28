
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        // Step 1: Adjacency list
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : flights) {
            int u = edge[0];
            int v = edge[1];
            int p = edge[2];

            adj.get(u).add(new int[]{v, p});
        }

        // Step 2: Track best cost for each node
        // at each number of flights used
        int[][] best = new int[n][k + 2];

        for (int[] row : best) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        best[src][0] = 0;

        // Step 3: PriorityQueue
        // {cost, node, flightsUsed}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        pq.offer(new int[]{0, src, 0});

        // Step 4: Dijkstra
        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int cost = curr[0];
            int node = curr[1];
            int flightsUsed = curr[2];

            if (cost > best[node][flightsUsed]) {
                continue;
            }

            if (node == dst) {
                return cost;
            }

            // Cannot take more than k+1 flights
            if (flightsUsed == k + 1) {
                continue;
            }

            for (int[] neighbour : adj.get(node)) {

                int v = neighbour[0];
                int price = neighbour[1];

                int newCost = cost + price;
                int newFlights = flightsUsed + 1;

                if (newCost < best[v][newFlights]) {

                    best[v][newFlights] = newCost;

                    pq.offer(new int[]{
                        newCost, v, newFlights
                    });
                }
            }
        }

        return -1;
    }
}
