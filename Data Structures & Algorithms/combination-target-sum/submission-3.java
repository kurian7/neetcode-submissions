class Solution {
    private List<List<Integer>> res;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        res = new ArrayList<List<Integer>>();
        List<Integer> cur = new ArrayList<>();
        backtrack(nums, target, cur, 0, 0);
        return res;
    }

    private void backtrack(int[] nums, int target, List<Integer> cur, int i ,int total){
        if(total == target){
          res.add(new ArrayList(cur));
          return;
        }
        if(total > target || i>=nums.length)
         return;
        cur.add(nums[i]);
        backtrack(nums, target, cur, i, nums[i]+total);
        cur.remove(cur.size()-1);
        backtrack(nums, target, cur, i+1, total); 
    }
}
