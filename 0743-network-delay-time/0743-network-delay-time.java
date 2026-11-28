class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i =0;i<=n;i++){
            adj.add(new ArrayList<>());

        }

        for(int[] edges:times){
            int u = edges[0];
            int v = edges[1];
            int w=edges[2];

            adj.get(u).add(new int[]{v,w});
        }
        int[] dist=new int[n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);
        
            dist[k]=0;
       
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) ->Integer.compare(a[0],b[0]));
        pq.offer(new int[]{0,k});
        


    while (!pq.isEmpty()) {

    int[] curr = pq.poll();

    int d = curr[0];
    int node = curr[1];

    if (d > dist[node]) {
        continue;
    }

    for (int[] neighbour : adj.get(node)) {

        int v = neighbour[0];
        int w = neighbour[1];

        int newDist = d + w;

        if (newDist < dist[v]) {

            dist[v] = newDist;

            pq.offer(new int[]{newDist, v});
        }
    }
}

int ans = 0;

for (int i = 1; i <= n; i++) {

    if (dist[i] == Integer.MAX_VALUE) {
        return -1;
    }

    ans = Math.max(ans, dist[i]);
}

return ans;

    
    }
}