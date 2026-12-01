class Solution {
    public int maxArea(int[] heights) {
        int max = 0;
		
		int l = 0;
		int r = heights.length - 1;
		while (l < r) {
			int area = Math.min(heights[l], heights[r]) * (r - l);
			max = Math.max(max, area);
			if (heights[r] > heights[l]) l++;
			else r--;
		}
		return max;
    }
}
        /*
       	int length = heights.length;
		
		int l = 0;
		int r = length - 1;
		int max = 0;
		while (l < r) {
			int lH = heights[l];
			int rH = heights[r];
			int area = Math.min(lH, rH) * (r - l);
			if (max < area) max = area;
			if (lH <= rH) l++;
			else r--;
		
		}
		
		return max; 
    }
}
*/