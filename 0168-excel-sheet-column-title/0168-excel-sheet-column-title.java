class Solution {
    public String convertToTitle(int n) {
        StringBuilder r = new StringBuilder();
        while(n > 0){
            n--;
            r.insert(0 , (char)('A'+n%26));
            n/=26;
        }
        return r.toString();
    }
}