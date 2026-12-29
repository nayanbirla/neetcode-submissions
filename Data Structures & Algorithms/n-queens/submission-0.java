class Solution {
    public List<List<String>> solveNQueens(int n) {
         
        char board[][]=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='.';
            }
        }

        List<List<String>> ans=new ArrayList<>();

        solve(board,0,n,ans);

        return ans;

    }

    void solve(char board[][],int i,int n,List<List<String>> ans){

        if(i==n){
            List<String> curr=new ArrayList<>();
            for(char b[]:board){
                 curr.add(new String(b));
            }
            ans.add(curr);
            return;
        }

        for(int j=0;j<n;j++){
            if(isSafe(board,i,j)){
                board[i][j]='Q';
                solve(board,i+1,n,ans);
                board[i][j]='.';
            }
        }
    }

    boolean isSafe(char board[][],int r,int c){
        
        for(int i=0;i<r;i++){
            if(board[i][c]=='Q') return false;
        }

        for(int i=r,j=c;i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q') return false;
        }

        for(int i=r,j=c;i>=0 && j<board.length;i--,j++){
            if(board[i][j]=='Q') return false;
        }
        return true;
    }
}
