class Solution {
    public int jump(int[] nums) {
        int maxIndex = 0;
        int end = 0;
        int jump = 0;
        for(int i = 0; i < nums.length - 1; i++) {
            maxIndex = Math.max(maxIndex, i + nums[i]);
            if(i == end) {
                jump++;
                end = maxIndex;
            }
        }
        return jump;
    }
}