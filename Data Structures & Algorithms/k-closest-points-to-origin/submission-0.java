class Solution {

    static class Node{
        int i;
        int j;
        Node(int i,int j){
            this.i=i;
            this.j=j;
        }
    }

    public int[][] kClosest(int[][] points, int k) {
        
        int ans[][]=new int[k][2];
        PriorityQueue<Node> pq=new PriorityQueue<>((a,b)->{
           int a1=((a.i-0)*(a.i-0) + (a.j-0)*(a.j-0));
           int b1=((b.i-0)*(b.i-0) + (b.j-0)*(b.j-0));
            return a1-b1;
        });

        for(int p[]:points){
            pq.add(new Node(p[0],p[1]));
        }
        int l=0;
        while(k>0 && pq.size()>0){
            Node curr = pq.poll();
            ans[l][0] = curr.i;
            ans[l][1] = curr.j;
            l++;
            k--;
        } 
        return ans;
           
    }
}
