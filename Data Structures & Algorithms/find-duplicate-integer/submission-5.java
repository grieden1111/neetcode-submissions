class Solution {
    public int findDuplicate(int[] nums) {
        int slow = 0;
        int fast = 0;
        int length = nums.length;
        while (true){
            slow = nums[slow];
            fast = nums[nums[fast]];
            if (slow == fast) break;
        }

        int second = 0;
        while (second != slow){
            slow = nums[slow];
            second = nums[second];
        }
        return slow;
    }
}
