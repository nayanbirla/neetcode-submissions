class Solution {
    public int countComponents(int n, int[][] edges) {
           
        boolean vis[]=new boolean[n];

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            adj.get(edges[i][1]).add(edges[i][0]);
            adj.get(edges[i][0]).add(edges[i][1]);
        }

        Queue<Integer> que = new LinkedList<>();
        int count=0;
        
        for(int i=0;i<n;i++){
        if(!vis[i]){
        que.add(i);
        count++;
        }
        
        vis[i]=true;
        while(!que.isEmpty()){
            int top = que.poll();
            
            for(i=0;i<adj.get(top).size();i++){
                if(!vis[adj.get(top).get(i)]){
                    que.add(adj.get(top).get(i));
                    vis[adj.get(top).get(i)]=true;
                }
            }
        }
    }
    return count;

    }
}
