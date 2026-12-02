class Solution {
    public int findMin(int[] nums) {
		
		int size = nums.length;
		
		int l = 0;
		int r = size - 1;
		while (l < r) {
			int m = l + (r - l) / 2;
			if (nums[m] < nums[r])  r = m;
			else l = m  + 1;
		}
		return nums[l];
    }
}

//lmao doesnt even work
        /* 
		//only time nums[0] will be less than nums[length - 1] is when it is increasing order.
		//so we can kinda cheese if there was no rotation
		int length = nums.length - 1;
		if (nums[0] < nums[length] || length == 0) return nums[0];
		
		int l = 0, r = length;
		 while (l <= r) {
			 int m = l + (r - 1) / 2;
			 
			 //the case that shows us, this must be the smallest number
			 if (nums[m] < nums[m - 1]) return nums[m];
			 
			 else if (nums[m] < nums[l]) r = m - 1;
			 else l = m + 1;
		 } 
		 return -1;
    }
}
*/
