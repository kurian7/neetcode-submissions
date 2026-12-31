class Solution {
    public int rob(int[] nums) {
        int mx = Math.max(nums[0], Math.max(robber(1, nums.length, nums), robber(0,nums.length-1, nums)));
        return mx;
    }
    private int robber(int i, int n, int[] nums){
        int r1 = 0, r2 = 0;
        for(int j = i; j<n; j++){
            int rob = Math.max(r1, r2+nums[j]);
            r2= r1;
            r1=rob;
        } 
        return r1;
    }
}
