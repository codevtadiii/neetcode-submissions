class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character, Integer> map = new HashMap<>();
        // int[] counts = new int[26];
        for(int i = 0; i<s.length(); i++ ){
            Character sc = s.charAt(i);
            Character tc = t.charAt(i);
            map.put(sc, map.getOrDefault(sc,0)+1 );
            map.put(tc, map.getOrDefault(tc,0)-1 );
        }
        for (int i:map.values()){
            if (i>0){
                return false;
            }
        }
        return true;
    }
}
