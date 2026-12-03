class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        ArrayList<Integer> arr = new ArrayList<>();

        for(int i = 0 ; i < nums.length ; i++){
            arr.add(index[i], nums[i]);
        }
        int[] ans = new int[nums.length];
        int idx = 0;
        for(int i : arr){
            ans[idx++] = i;
        }
        return ans;
    }
}