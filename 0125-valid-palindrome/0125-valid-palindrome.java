class Solution {
    public boolean isPalindrome(String s) {
     
     String rev="";
     s=s.toLowerCase().replaceAll("[^a-z0-9]","");
     int i;
     for(i=s.length()-1;i>=0;i--){
        rev+=s.charAt(i);
     } 
     return s.equals(rev);
    }
}