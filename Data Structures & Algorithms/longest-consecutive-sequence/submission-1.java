class Solution {
    public int longestConsecutive(int[] nums) {
        int longest=1;
        if(nums.length==0) return 0;
        HashSet<Integer> set = new HashSet<>();
        for (int i=0; i< nums.length ; i++){
            set.add(nums[i]);
        }
     for(int num:nums){
        if(!set.contains(num -1)){
            int  currentlen = 1;
           int  currentnum = num;
            while(set.contains(currentnum+1))   {
               
                
                currentlen++;
                currentnum++;
            }
            longest = Math.max(longest ,currentlen);
        }}
        return longest;
    }
}
