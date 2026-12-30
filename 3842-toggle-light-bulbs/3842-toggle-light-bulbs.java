class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] ans = new int[101];
        for(int i : bulbs){
            if(ans[i] == 0){
                ans[i] = 1;
            }else{
                ans[i] = 0;
            }
        }
        ArrayList<Integer> f = new ArrayList<>();
        int idx = 0;
        for(int i = 0 ; i < ans.length ; i++){
            if(ans[i] == 1){
                f.add(i);
            }
        }
        return f;
    }
}