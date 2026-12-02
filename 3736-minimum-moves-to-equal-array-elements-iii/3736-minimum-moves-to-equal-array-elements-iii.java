class Solution {
    public int minMoves(int[] nums) {
        int n = 0;
        int max = 0;
        int maxEl = 0;
        for(int i = 0; i<nums.length; i++){
            if(nums[i] > maxEl){
                maxEl= nums[i];

            }
        }
        for(int i = 0; i<nums.length; i++){
            n += maxEl- nums[i];
        }
        return n;
    }
}