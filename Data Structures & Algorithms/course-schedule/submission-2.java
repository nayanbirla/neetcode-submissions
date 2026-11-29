class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
       ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
       int indegree[]=new int[numCourses];
       for(int i=0;i<numCourses;i++){
        adj.add(new ArrayList<>());
       }

       for(int i=0;i<prerequisites.length;i++){
        adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        indegree[prerequisites[i][0]]++;
       }

       Queue<Integer> que=new LinkedList<>();
       for(int i=0;i<numCourses;i++){
        if(indegree[i]==0){
            que.add(i);
        }
       }

       while(!que.isEmpty()){
        int top = que.poll();
        
        for(int i=0;i<adj.get(top).size();i++){
            indegree[adj.get(top).get(i)]--;
            if(indegree[adj.get(top).get(i)]==0) que.add(adj.get(top).get(i));
        }
        
       }
       for(int i=0;i<numCourses;i++){
        if(indegree[i]>0) return false;
       }
       return true;

    }
}
