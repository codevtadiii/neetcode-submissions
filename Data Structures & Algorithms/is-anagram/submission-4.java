class Solution {
    public boolean isAnagram(String s, String t) {
        int[] arr = new int[256];
        int sl = s.length();
        int tl = t.length();
        if(sl != tl){
            return false;
        }
        for(int i=0; i<sl; i++){
            arr[s.charAt(i)]++;
            arr[t.charAt(i)]--;
        }
        for(int n:arr){
            if (n!=0){
                return false;
            }
        }
        return true;
    }
}