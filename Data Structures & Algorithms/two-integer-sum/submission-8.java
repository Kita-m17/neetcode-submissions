class Solution {
    public int[] twoSum(int[] nums, int target) {
        List<Integer> list = new ArrayList<>();

        for(int i = 0; i<nums.length; i++){
            if(list.contains(target - nums[i])){
                return new int[]{list.indexOf(target-nums[i]), i};
            }

            list.add(nums[i]);
        }

        return new int[]{};
    }
}
