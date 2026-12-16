class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i =0; i< nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);}
        int n = map.size();
        int[] numbers = new int[n];
        int[] freq = new int[n];
        int index = 0 ;
        // hash to arrays
        for (int key: map.keySet()){
              numbers[index] = key;
              freq[index] = map.get(key);
              index++;
        }
        for(int i = 0; i<n; i++){
    for(int j= i+1 ; j< n ; j++){
        if(freq[j]>freq[i]){
            int temp = freq[i];
            freq[i] = freq[j];
            freq[j]= temp;
           int temp2 = numbers[i];
           numbers[i] = numbers[j];
            numbers[j] = temp2;

    }}
        }
        // result
        int[] result = new int[k];
        for (int i =0 ; i< k; i++){
            result[i] = numbers[i];
        }
        return result;
    
}

}
