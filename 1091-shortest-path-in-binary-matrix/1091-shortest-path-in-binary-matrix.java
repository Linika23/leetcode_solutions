
class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        // If starting or destination cell is blocked
        if(grid[0][0] == 1 || grid[n-1][m-1] == 1) {
            return -1;
        }

        int[][] dist = new int[n][m];

        for(int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // count, row, col
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[0], b[0])
        );

        dist[0][0] = 1;
        pq.offer(new int[]{1, 0, 0});

        // 8 possible directions
        int[] dr = {-1,-1,-1,0,0,1,1,1};
        int[] dc = {-1,0,1,-1,1,-1,0,1};

        while(!pq.isEmpty()) {

            int[] cell = pq.poll();

            int count = cell[0];
            int r = cell[1];
            int c = cell[2];

            // Skip outdated entries
            if(count > dist[r][c]) {
                continue;
            }

            // Destination reached
            if(r == n-1 && c == m-1) {
                return count;
            }

            // Explore 8 neighbours
            for(int i = 0; i < 8; i++) {

                int nr = r + dr[i];
                int nc = c + dc[i];

                if(nr >= 0 && nr < n &&
                   nc >= 0 && nc < m &&
                   grid[nr][nc] == 0) {

                    int newCount = count + 1;

                    if(newCount < dist[nr][nc]) {

                        dist[nr][nc] = newCount;

                        pq.offer(new int[]{
                            newCount, nr, nc
                        });
                    }
                }
            }
        }

        return -1;
    }
}
