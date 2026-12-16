class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }
        int max = 0;
        for (int num : numSet) {
            if (!numSet.contains(num - 1)) {
                int count = 0;
                int cur = num;
                while (numSet.contains(cur)) {
                    count++;
                    cur++;
                }
                max = Math.max(count, max);
            }
        }
        return max;        
    }
}