class Solution {
    public int maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;
        int smax =  Integer.MIN_VALUE;
        for(int i:nums){
            if(i>=max){
                smax= max;
                max = i;
            }
            else  if(i != max && smax < i){
                smax = i;
            }  
        }
        System.out.println(max);
        System.out.println(smax);
        return (max-1) * (smax-1);
    }
}