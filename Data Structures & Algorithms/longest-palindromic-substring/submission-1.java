class Solution {

    boolean isPalindrome(String s,int i,int j,int dp[][]){
        if(i>j) return true;

        if(dp[i][j]!=-1){
            return dp[i][j]==0?false:true;
        }

        if(s.charAt(i)!=s.charAt(j)){
            dp[i][j]=0;
            return false;
        }

        dp[i][j]=isPalindrome(s,i+1,j-1,dp)?1:0;

        return dp[i][j]==0?false:true;
    }

    public String longestPalindrome(String s) {
        int start=0,end=0;
        int dp[][]=new int[s.length()][s.length()];
        for(int d[]:dp){
            Arrays.fill(d,-1);
        }
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                if(isPalindrome(s,i,j,dp) && (end-start)<j-i){
                    start=i;
                    end=j;
                }
            }
        }
        return s.substring(start,end+1);
    }
}
