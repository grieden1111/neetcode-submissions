class Solution {
    public int characterReplacement(String s, int k) {

        HashMap<Character, Integer> hm = new HashMap<>();
		int result = 0;
		int l = 0;
		char c;
		int maxF = 0;
		for (int r = 0; r < s.length(); r++) {
			if (!hm.containsKey(c = s.charAt(r))) {
				hm.put(c, 1);
			}
			else hm.replace(c, (hm.get(c) + 1));
			maxF = Math.max(maxF, hm.get(c));
			while (r - l + 1 - maxF > k) {
				hm.put(s.charAt(l), hm.get(s.charAt(l)) - 1);
				l++;
			} 
			result = Math.max(result, (r-l+1));
		}
	    return result;
    }
}
