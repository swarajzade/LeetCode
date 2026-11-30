import java.util.*;
class Solution {
    public long minCost(int n, String colors, int[][] edges) {
        List<Integer>[] g = new ArrayList[n];
        for(int i=0; i<n; i++) g[i] = new ArrayList<>();
        for(int[] e : edges){
            g[e[0]].add(e[1]);
            g[e[1]].add(e[0]);
        }
        int[] p = new int[n], sz = new int[n], ord = new int[n];
        Arrays.fill(p, -1);

        int k = 0;
        ord[k++] = 0;

        for(int i=0; i<k; i++){
            int u = ord[i];
            for(int v : g[u]) {
                if( v != p[u]){
                    p[v] = u;
                    ord[k++] = v;
                }
            }
        }
        long base = 0, ans=0;
        long[] dp = new long[n];

        for(int i=n-1; i>=0; i--){
            int u = ord[i];
            sz[u] = 1;
            for(int v : g[u]){
                if(p[v] == u){
                    sz[u] += sz[v];
                    dp[u] += Math.max(0, dp[v]);
                }
            }
            long w = sz[u];
            if(colors.charAt(u) == 'R'){
                base += w;
                dp[u] += w;
            }else{
                dp[u] -= w;
            }
            ans = Math.max(ans, dp[u]);
        }
        return base - ans;
    }
}