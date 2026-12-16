class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // 0 ,1,..  -> a,b,..
        // eat -> 1 1 1 for ate 1 1 1 same frq array
        HashMap <String , List<String>> map = new HashMap<>();
        for(String s : strs){
            int[] count = new int[26];
            // for every word 
            for (char ch: s.toCharArray()){
                count[ch-'a']++;
            }
            String key = Arrays.toString(count);  // key is 014 for abe     
        if(!map.containsKey(key)){
            map.put(key,new ArrayList<>());
        }
        map.get(key).add(s);   

        }
        return new ArrayList<>(map.values());
    }
}
