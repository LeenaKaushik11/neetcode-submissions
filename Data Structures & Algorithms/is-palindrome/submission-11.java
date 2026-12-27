class Solution {
    public boolean isPalindrome(String s) {
        int l=0;
        int r=s.length()-1;
        s=s.toLowerCase();
        
        while(l<r){
            while(l<r && !isAlphaNum(s.charAt(l))) l++;
            while(l<r && !isAlphaNum(s.charAt(r))) r--;
            if(s.charAt(l)!= s.charAt(r)) {return false;}
            //System.out.println(s.charAt(l)+" "+s.charAt(r));
            l++;
            r--;
        }
        return true;
    }
    boolean isAlphaNum(char c){
        if((c>='A' && c<='Z') || (c>='a' &&c<='z') || (c>='0' && c<='9')) return true;
        return false;
    }
}
