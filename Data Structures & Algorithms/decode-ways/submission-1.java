class Solution {

    int check(String s,int i,int dp[]){
        
        if(i==s.length()) return 1;

        if(dp[i]!=-1) return dp[i];

        int one=0,two=0;
        if(s.charAt(i)!='0')
        one = check(s,i+1,dp);

        if(i+1<s.length()){
            int num = Integer.parseInt(s.substring(i,i+2));
            if(num>=10 && num<=26){
                two = check(s,i+2,dp);
            }
        } 
        return dp[i]=one + two;
    }

    public int numDecodings(String s) {
        if(s.charAt(0)=='0' || (s.charAt(s.length()-1)=='0' && s.charAt(s.length()-2)>'2')) return 0;
         
        int dp[]=new int[s.length()];

        Arrays.fill(dp,-1);

        return check(s,0,dp);
    }
}
