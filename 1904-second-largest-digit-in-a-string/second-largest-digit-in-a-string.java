class Solution {
    public int secondHighest(String s) {
        int sec  = -1;
        int max = -1;
        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch >= '0' && ch <='9'){
                int num = (int) ch - '0';
                if(num > max) {
                    sec = max;
                    max = num;
                }
                else if(num != max && num > sec){
                    sec = num;
                }
            }
        }
        return sec;
        
    }
}