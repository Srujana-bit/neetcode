class Solution {
    public int findMin(int[] nums) {
        int low =0;
        int n = nums.length;
        int high = n-1;
        while(low < high){
            int mid = (low + high)/2;
            if( nums[mid] < nums[high]){
                // right half sorted
                  high = mid;
              }
            else{
                // left is sorted
                low = mid+1;
            }

        }
        return nums[low];
    }
}
