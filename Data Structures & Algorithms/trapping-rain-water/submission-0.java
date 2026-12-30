class Solution {
    public int trap(int[] height) {
    //  height = [0,2,0,3,1,0,1,3,2,1]
    //           [0,0,2,0,2,3,2,0,0,0]
    //             9  
    // left max= [0,2,2,3,3,3,3,3,3,3]
    //right max= [3,3,3,3,3,3,3,3,2,1]
    //min(l,r)-h=[0,0,2,0,2,3,2,0,0,0]
     //sum of [0,0,2,0,2,3,2,0,0,0]= 9
     int left=0;
     int n = height.length;
     int right = n-1;
     int leftmax =0;
     int rightmax =0;
     int total =0;
     while(left<right){
        if(height[left] <height[right]){
            if(height[left] >= leftmax ){
                leftmax = height[left];
            }
            else{
                total += leftmax - height[left];
            }
            left++;
        }
        else{
            if(height[right] >= rightmax){
                rightmax = height[right];
            }
            else{
                total += rightmax - height[right];
            }
            right--;
        }
     }
     return total;

    
    }}
