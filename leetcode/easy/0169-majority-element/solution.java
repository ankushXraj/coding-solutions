class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int count = 0 ;
        int maj = 0; 
        
    for (int i = 0; i<n ; i++) {
        if (count == 0)
        {
            count = 1 ; 
            maj = nums[i] ;
             
        } 
        else  if (count == 1 ){
            count ++;
        }
else {
    count -- ; 
}
    } 

    return maj; 

    }
}