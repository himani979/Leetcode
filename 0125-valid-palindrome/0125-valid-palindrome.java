class Solution {
    public boolean isPalindrome(String s) {
       s = s.toLowerCase();
       String ch="";
       for(int i=0;i<s.length();i++){
        if(Character.isLetterOrDigit(s.charAt(i))){
            ch=ch+s.charAt(i);
        }
       }
          int left=0;
          int right=ch.length()-1;
          while(left<right){
            if(ch.charAt(left)==ch.charAt(right)){
                left++;
                right--;
            }else{
                return false;
            }
          }       
    
     return true;
    }
}