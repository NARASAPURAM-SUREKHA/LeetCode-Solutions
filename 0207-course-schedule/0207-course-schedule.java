class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        int[] indeg = new int[numCourses];
        for(int[] p:prerequisites){
            int u=p[0];
            int v=p[1];
            adj.get(v).add(u);
            indeg[u]++;
        }
        Queue<Integer> q= new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indeg[i] ==0){
                q.offer(i);
            }
        }
        int cnt=0;
        while( !q.isEmpty()){
            int node =q.poll();
            cnt++;
            for(int a:adj.get(node)){
                indeg[a]--;
                if(indeg[a]==0) q.offer(a);
            }
        }
        if(cnt==numCourses) return true;
        return false;
    }
}