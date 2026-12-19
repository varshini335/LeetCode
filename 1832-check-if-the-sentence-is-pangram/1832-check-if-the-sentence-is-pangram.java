class Solution {
    public boolean checkIfPangram(String sentence) {
    //  String s = sentence.charAt(0);
    HashSet<Character>ans = new HashSet<>();
    int i,count=0;
    for(i=0;i<sentence.length();i++){
        if(sentence.charAt(i)>='a' && sentence.charAt(i)<='z'){
            ans.add(sentence.charAt(i));
        }
    }
    if(ans.size()==26){
        return true;
    }
    return false;
    }
}