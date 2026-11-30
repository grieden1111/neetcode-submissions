class Solution {
    public int[] twoSum(int[] numbers, int target) {	
	    int l = 0;
		int r = numbers.length - 1;
		
		while (true) {
			int LN = numbers[l];
			int RN = numbers[r];
			if (LN + RN > target) r--;
			else if (LN + RN < target) l++;
			else return new int[] {++l, ++r};
		}
	}
        
        
        
    /* 
        

        
        int l = 0;
		int r = numbers.length - 1;
		
		while (true) {
			int lNum = numbers[l];
			int rNum = numbers[r];
			if (lNum + rNum == target) return new int []{++l, ++r};
			if (lNum + rNum < target) {
				l++;
			} else r--;
		}
    }
    */
}
