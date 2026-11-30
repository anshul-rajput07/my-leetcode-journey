class Solution {
    public boolean wordPattern(String pattern, String s) {
        HashMap<Character,String> hash = new HashMap<>();
        HashSet<String> set = new HashSet<>();
        String[] arr = s.split(" ");
        int idx = 0;
        if(arr.length != pattern.toCharArray().length){
            return false;
        }
        for(char i : pattern.toCharArray()){
            if(hash.containsKey(i)){
                if(!hash.get(i).equals(arr[idx++])){
                    return false;
                }
            }
            else{
                if(set.contains(arr[idx])){
                    return false;
                }
                set.add(arr[idx]);
                hash.put(i,arr[idx++]);
                
                if(idx == arr.length){
                    break;
                }
            }
        }
        return true;
        
    }
}