class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        
        int indegree[]=new int[numCourses];

        for(int i=0;i<prerequisites.length;i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
            indegree[prerequisites[i][0]]++;
        }

        Queue<Integer> que= new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0) que.add(i);
        }

        int ans[]=new int[numCourses];
        int count=0;
        while(!que.isEmpty()){
            int top = que.poll();
            ans[count++]=top;
            for(int i:adj.get(top)){
                indegree[i]--;
                if(indegree[i]==0){
                    que.add(i);
                }
            }
        }

        if(count==numCourses) return ans;
        return new int[0];
    }
}
