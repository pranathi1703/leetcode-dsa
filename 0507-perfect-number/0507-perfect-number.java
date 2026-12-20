class Solution {
    public boolean checkPerfectNumber(int num) {
        if(num==1) return false;
        int ans = 1;
        for(int n = 2; n <= num/2;n++){
            if(num % n == 0){
                ans+=n;
            }
        }
        return ans == num;

    }
}