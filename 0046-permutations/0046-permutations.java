class Solution {
    public List<List<Integer>> permute(int[] nums) {
      List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, result);
        return result;
    }
     public void backtrack(int[] nums, int index, List<List<Integer>> result) {
        // Base case: when index reaches the end, add the current permutation
        if (index == nums.length) {
            List<Integer> current = new ArrayList<>();
            for (int num : nums) {
                current.add(num);
            }
            result.add(current);
            return;
        }

        // Try placing every remaining element at the current 'index'
        for (int i = index; i < nums.length; i++) {
            swap(nums, index, i);              // 1. Choose (swap)
            backtrack(nums, index + 1, result); // 2. Explore next position
            swap(nums, index, i);              // 3. Un-choose (backtrack)
        }
    }

    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    }