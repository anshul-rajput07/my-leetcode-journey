class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> h = new HashMap<>();
        for(int i = 0 ; i < arr.length ; i++){
            int count = h.getOrDefault(arr[i] , 0);
            h.put(arr[i],count + 1);
        }
        int idx = 0;
        String[] ans = new String[1000];
        for(String s : arr){
            if(h.get(s) == 1){
                ans[idx++] = s;
            }
        }
        if(ans[k - 1] != null){
            return ans[k - 1];
        }else{
            return "";
        }
    }
}