class Solution {
    int[] parent;
    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY)parent[rootX]=rootY;
    }
    public boolean[] friendRequests(int n,int[][] restrictions,int[][] requests) {
        parent = new int[n];
        for (int i = 0;i<n;i++){
            parent[i] =i;
        }
        boolean[] result = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int rootU = find(u);
            int rootV = find(v);
            boolean valid = true;
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }
            for (int[] r : restrictions) {
                int rootX = find(r[0]);
                int rootY = find(r[1]);
                if ((rootU ==rootX &&rootV==rootY)||(rootU==rootY &&rootV==rootX)){
                    valid = false;
                    break;
                }
            }
            result[i] =valid;
            if (valid)union(rootU,rootV);
       }
        return result;
    }
}