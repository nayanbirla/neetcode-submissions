class Solution {

    void expand(String s,int j,int k,int ans[]){
        while(j>=0 && k<s.length()){
            if(s.charAt(j)==s.charAt(k)){   
                if((ans[1]-ans[0])<(k-j)){
                    ans[0]=j;
                    ans[1]=k;
                }
                j--;
                k++;
            }else{
              break;
            }
    }
    }

    public String longestPalindrome(String s) {
        int ans[]=new int[2];
        for(int i=0;i<s.length();i++){
            expand(s,i,i,ans);
            expand(s,i,i+1,ans);
            }
            return s.substring(ans[0],ans[1]+1);
        }    
    }


