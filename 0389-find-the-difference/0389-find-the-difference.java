class Solution {
    public char findTheDifference(String s, String t) {
       int i,j;
       char[] k = s.toCharArray();
       char[] p = t.toCharArray();
       for(i=0;i<k.length;i++){
        for(j=0;j<p.length;j++){
             if (p[j] == k[i]) {   // ✅ use p[j] instead of p.charAt(j)
                    p[j] = '#';       // ✅ mark matched char so it’s not reused
                    break;
                }
            }
        }
        // the leftover character in t is the answer
        for (char c : p) {
            if (c != '#') {
                return c;
            }
        }
        return ' ';  
    }
}