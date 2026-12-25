import java.util.*;

class Solution {
    public int findCircleNum(int[][] isConnected) {

        int n = isConnected.length;
        int provinces = 0;

        boolean vis[] = new boolean[n];
        Arrays.fill(vis, false);

        for(int i = 0; i < n; i++){
            if(!vis[i]){
                provinces++;
                dfs(isConnected, vis, i);
            }
        }

        return provinces;
    }

    public void dfs(int[][] isConnected, boolean[] vis, int node){
        
        int n = isConnected.length;

        vis[node] = true;
        
        for(int i = 0; i < n; i++){
            if(isConnected[node][i] == 1 && !vis[i]){
                dfs(isConnected, vis, i);
            }
        }
    }
}