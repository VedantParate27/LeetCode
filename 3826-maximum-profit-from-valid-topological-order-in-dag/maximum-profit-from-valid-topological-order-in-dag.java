class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prereq = new int[n];

        // Store dependencies of each node
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prereq[v] |= (1 << u);
        }

        int size = 1 << n;

        int[] dp = new int[size];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {

            // Skip invalid states
            if (dp[mask] == -1)
                continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Node already processed
                if ((mask & (1 << i)) != 0)
                    continue;

                // Check all dependencies are processed
                if ((mask & prereq[i]) == prereq[i]) {

                    int newMask = mask | (1 << i);

                    dp[newMask] = Math.max(
                        dp[newMask],
                        dp[mask] + score[i] * pos
                    );
                }
            }
        }

        return dp[size - 1];
    }
}