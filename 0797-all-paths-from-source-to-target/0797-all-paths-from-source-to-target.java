
class Solution {

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {

        // 1. Store all possible paths
        List<List<Integer>> ans = new ArrayList<>();

        // 2. Store the current path
        List<Integer> path = new ArrayList<>();

        // 3. Start DFS from source node 0
        path.add(0);
        dfs(0, graph, path, ans);

        // 4. Return all paths
        return ans;
    }

    private void dfs(int node, int[][] graph,
                     List<Integer> path,
                     List<List<Integer>> ans) {

        // Base case: destination reached
        if (node == graph.length - 1) {
            ans.add(new ArrayList<>(path));
            return;
        }

        // Explore all neighbours
        for (int v : graph[node]) {

            // Choose
            path.add(v);

            // Explore
            dfs(v, graph, path, ans);

            // Backtrack (undo choice)
            path.remove(path.size() - 1);
        }
    }
}
