class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
       HashMap<Character,Integer>map1=new HashMap<>();
        HashMap<Character,Integer>map2=new HashMap<>();
      for(Character c : ransomNote.toCharArray()){
            map1.put(c,map1.getOrDefault(c,0)+1);
        }
          for(Character c1: magazine.toCharArray()){
            map2.put(c1,map2.getOrDefault(c1,0)+1);
        }
        for(Character key:map1.keySet()){
            if(!map2.containsKey(key) ||map2.get(key) < map1.get(key)){
                return false;
            }
        }
        return true;
    }
}