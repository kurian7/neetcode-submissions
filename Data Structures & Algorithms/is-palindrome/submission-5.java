class Solution {
    public boolean isPalindrome(String s) {
       int l = 0;
       int r = s.length()-1;
       while(l<r){
        while(!Character.isLetterOrDigit(s.charAt(r)) && l<r){
            r--;
        }
        while(!Character.isLetterOrDigit(s.charAt(l)) && l<r){
            l++;
        }
        if(Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))){
         return false;
       } 
       r--;
       l++;
    }
    return true;
    }
}
