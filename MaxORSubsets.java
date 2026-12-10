class MaxORSubsets {
    public int countMaxOrSubsets(int[] nums) {
        int maxOR = 0;

        for (int num : nums) {
            maxOR |= num;
        }

        return count(nums, 0, 0, maxOR);
    }

    public int count(int[] nums, int index, int currentOR, int maxOR) {
        if (index == nums.length) {
            if (currentOR == maxOR)
                return 1;
            return 0;
        }

        // Include current element
        int take = count(nums, index + 1, currentOR | nums[index], maxOR);

        // Exclude current element
        int skip = count(nums, index + 1, currentOR, maxOR);

        return take + skip;
    }
}