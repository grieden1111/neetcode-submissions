class Solution {
    public int trap(int[] height) {
        	
		int size = height.length;
		int [] pre = new int[size];
		
		int max = 0;
		for (int i = 0; i < size; i++) {
			max = (height[i] > max)? height[i]: max;
			pre[i] = max;
		}
		
		int sum = 0;
		max = 0;
		for (int i = size - 1; i > 0; i--) {
			max = (height[i] > max)? height[i] : max;
			int trap;
			sum += ((trap = Math.min(max, pre[i]) - height[i]) > 0)? trap : 0;
		}
		
		return sum;
	}
}

        /*
        int length = height.length;
		int[] Lmax = new int[length];
		int[] Rmax = new int[length]; 
		int[] min = new int[length];
		
		// can skip first index cause will always be zero (new array initialized with 0)
		for (int i = 1; i < length; i++) {
			Lmax[i] = (Lmax[i-1] > height[i-1]) ? Lmax[i-1] : height[i-1];
			
		}
		// can skip last index cause will always be zero (new array initialized with 0)
		for (int i = length - 2; i > 0; i--) {
			Rmax[i] = (Rmax[i+1] > height[i+1]) ? Rmax[i+1] : height[i+1];
		}
		
		int trappedWater = 0;
		for (int i = 0; i < length; i++) {
			min[i] = Math.min(Lmax[i], Rmax[i]) - height[i];
			if (min[i] > 0) trappedWater += min[i];
		}
		return trappedWater;
    }
    
}

*/