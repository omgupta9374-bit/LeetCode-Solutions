class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int max_sum = 0;
        int j = 0;
        while(j < nums.length){
            if(nums[j] == 1 ){
                count++;
            }else{
                max_sum = Math.max(max_sum ,count);
                count = 0;
            }
            j++;
        }
        return Math.max(max_sum ,count);
    }
}