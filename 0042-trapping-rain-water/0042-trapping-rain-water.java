class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int ans = 0;

        int leftMax = 0, rightMax = 0;
        int start = 0, end = n-1;

        while(start < end){
            leftMax = Math.max(leftMax, height[start]);
            rightMax = Math.max(rightMax, height[end]);

            if(leftMax < rightMax){
                ans += leftMax - height[start];
                start++;
            }else{
                ans += rightMax - height[end];
                end--;
            }
        }

        return ans;
    }
}