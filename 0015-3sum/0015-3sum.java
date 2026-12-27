class Solution {

    public List<List<Integer>> threeSum(int[] nums) {

        Arrays.sort(nums);

        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < nums.length - 2; i++) {

            // Skip duplicate first elements
            if (i > 0 && nums[i] == nums[i - 1])
                continue;

            int target = -nums[i];

            List<List<Integer>> pairs =
                twoSum(nums, i + 1, target);

            for (List<Integer> pair : pairs) {
                List<Integer> triplet = new ArrayList<>();

                triplet.add(nums[i]);
                triplet.add(pair.get(0));
                triplet.add(pair.get(1));

                result.add(triplet);
            }
        }

        return result;
    }

    // Separate 2Sum function using Two Pointers
    public List<List<Integer>> twoSum(
        int[] nums, int start, int target) {

        List<List<Integer>> pairs = new ArrayList<>();

        int left = start;
        int right = nums.length - 1;

        while (left < right) {

            int sum = nums[left] + nums[right];

            if (sum == target) {

                pairs.add(Arrays.asList(
                    nums[left], nums[right]
                ));

                left++;
                right--;

                // Skip duplicates
                while (left < right &&
                       nums[left] == nums[left - 1])
                    left++;

                while (left < right &&
                       nums[right] == nums[right + 1])
                    right--;

            }
            else if (sum < target) {
                left++;
            }
            else {
                right--;
            }
        }

        return pairs;
    }
}