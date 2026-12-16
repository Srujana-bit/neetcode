class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
         HashMap<Integer,Integer> map = new HashMap<>(); //out of loop
        for (int i =0; i< n ; i++){
          
           int needed = target - nums[i];
           if(map.containsKey(needed)){  // check key
              return new int[]{map.get(needed),i}; //return indices using .get
           }
           map.put(nums[i],i);
           
        }
        return new int[]{}; //empty list
    


    }
}
