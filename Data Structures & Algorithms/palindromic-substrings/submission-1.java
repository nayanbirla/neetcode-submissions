class Solution {
    public int countSubstrings(String s) {
        int count=0;
        int dp[][]=new int[s.length()][s.length()];
        for(int d[]:dp){
            Arrays.fill(d,-1);
        }
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                if(isPalindrome(s,i,j,dp)){
                    count++;
                }
            }
        }
        return count;
    }

    boolean isPalindrome(String s,int i,int j,int dp[][]){
        
        if(i>j) return true;

        if(dp[i][j]!=-1) return dp[i][j]==0?false:true;

        if(s.charAt(i)!=s.charAt(j)) return false;

        dp[i][j]=isPalindrome(s,i+1,j-1,dp)==false?0:1;

        return dp[i][j]==0?false:true;
    }
}
