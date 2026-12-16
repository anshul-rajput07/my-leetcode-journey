class Solution {
    public int trap(int[] height) {
        int[] left_max = new int[height.length];
        int[] right_max = new int[height.length];
        int max = height[0];
        int idx = 0;
        for(int i : height){
            
            if(max < i){
                max = i;
            }
            left_max[idx++] = max;
        }
        max = height[height.length - 1];
        idx -= 1;
        for(int i = height.length - 1 ; i >= 0 ; i--){
            if(max < height[i]){
                max = height[i];
            }
            right_max[idx--] = max;
        }
        int ans = 0;
        for(int i = 0 ; i < height.length ; i++){
            ans += (Math.min(right_max[i] , left_max[i]) - height[i]);
        }
        return ans;
    }
}