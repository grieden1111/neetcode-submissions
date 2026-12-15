class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());
		int [] result = new int [nums.length - k + 1];
		int counter = 0;
		int max = nums[0];
		for (int i = 0; i < k; i++) {
			q.add(nums[i]);
		}
		
		result[counter++] = q.peek();
		int l = 0;
		for (int r = k; r < nums.length; r++) {
			q.remove(nums[l++]);
			q.add(nums[r]);
			result[counter++] = q.peek();
		}
		return result;
    }
}
