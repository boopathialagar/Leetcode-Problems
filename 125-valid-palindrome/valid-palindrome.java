class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length()-1;
        while(left<right){
            char ch01 = s.charAt(left);
            char ch02 = s.charAt(right);
            if(!((ch01 >= 'A' && ch01 <='Z') ||
            (ch01 >='a' && ch01 <= 'z' ) ||
            (ch01 >= '0' && ch01 <= '9'))
            ) {
                left++;
            }
            else if(!((ch02 >= 'A' && ch02 <='Z') ||
            (ch02 >='a' && ch02 <= 'z' ) ||
            (ch02 >= '0' && ch02 <= '9')
            )) {
                right--;
            }
            else{
                    
                  if(s.charAt(left) >='A' && s.charAt(left) <='Z'){
                   ch01 = (char)(s.charAt(left)+32);
                  }
                  if( s.charAt(right) >='A' &&  s.charAt(right) <='Z'){
                   ch02 = (char)( s.charAt(right)+32);
                  }
       
                   if(ch01 != ch02){
                       return false;
                   }
                   left++;
            right--;
            }
            
            
        }
        return true;
    }
}