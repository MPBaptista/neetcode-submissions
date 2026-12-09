class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> numbersSet = new HashSet<>();
        for (int num : nums) {
            numbersSet.add(num);
        }
        return nums.length != numbersSet.size();
    }
}
