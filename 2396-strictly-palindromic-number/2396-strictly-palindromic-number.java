class Solution {
    public boolean isStrictlyPalindromic(int n) {
        int number = n;
        for(int i=2; i<= n-2; i++){
            String str = findBase(number, i);
            boolean isBasePalindrome = isPalindrome(0, str.length()-1, str);
            if( !isBasePalindrome ){
                return false;
            }
        }
        return true;
    }
    public String findBase(int number, int base){
        String str = "";
        while(number >= base){
            int reminder = number % base;
            str = reminder + str;

            number /= base;
        }
        str = number + str;
        return str;
    }
    public boolean isPalindrome(int left, int right, String str){
        while( left < right ){
            if( str.charAt(left) != str.charAt(right--)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}