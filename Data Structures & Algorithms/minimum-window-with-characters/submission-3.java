class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character, Integer> have = new HashMap<>();
		HashMap<Character, Integer> need = new HashMap<>();
		
		int requiredMatches = 0;
		for (int i = 0; i < t.length(); i++) {
			char h = t.charAt(i);
			if (!have.containsKey(h)) requiredMatches++;
			have.put(h, have.getOrDefault(h, 0) + 1);
		}
		int matches = 0;
		int result = Integer.MAX_VALUE;
		int leftBound = -1;
		int rightBound = s.length() + 1;
		int l = 0;
		for (int r = 0; r < s.length(); r++) {
			char c = s.charAt(r);
			
			if (have.containsKey(c)) {
				int value;
				need.put(c, (value = need.getOrDefault(c, 0) +1));
				if (value == have.get(c) && value - 1 < have.get(c)) {
					matches++;
					while (requiredMatches == matches && l <= r) {
						char p = s.charAt(l);
						if (!have.containsKey(p)) {
							l++;
							continue;
						}
						need.replace(p, need.get(p) - 1);
						if (need.get(p) < have.get(p)) {
							matches--;
							int tmpResult = result;
							result = Math.min(result, (r - l + 1));
							if (tmpResult != result) {
								leftBound = l;
								rightBound = r + 1;
							}	
						}
					
						l++;
					
					}
				}
			}
			
		}
		return (result == Integer.MAX_VALUE) ? "" : s.substring(leftBound, rightBound);
    }
}