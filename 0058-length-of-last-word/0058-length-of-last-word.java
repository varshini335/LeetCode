class Solution {
    public int lengthOfLastWord(String s) {
        String[] words = s.trim().split(" ");
      //  int count=words.length;

       return (words[words.length-1].length());
    }
}