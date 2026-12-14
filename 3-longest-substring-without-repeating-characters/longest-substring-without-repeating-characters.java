class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left =0;
        int best =0;
        Map<Character,Integer> map = new HashMap<>();
        for(int right=0;right<s.length();right++){
            char ch = s.charAt(right);
            if(map.containsKey(ch) && map.get(ch) >= left){
                left = map.get(ch)+1;
            }
            map.put(ch,right);
            best = Math.max(best,right-left+1);
        }
        return best;
    }
}