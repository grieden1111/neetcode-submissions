class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;
        int [] s1Alph = new int[26];
		int [] s2Alph = new int[26];
		
		for (int i = 0; i < s1.length(); i++) {
			s1Alph[s1.charAt(i) - 'a']++;
			s2Alph[s2.charAt(i) - 'a']++;
		}
		int matches = 0;
		for (int j = 0; j < 26; j++) {
			if (s1Alph[j] == s2Alph[j]) matches++;
		}
		
		int r = s1.length();
		for (int l = 0; r < s2.length(); l++,r++) {
			if (matches == 26) return true;
			
			int index = s2.charAt(r) - 'a';
			s2Alph[index]++;
			
			if (s2Alph[index] == s1Alph[index]) matches++;
			else if (s2Alph[index] == s1Alph[index]+1) matches--;
			
			
			index = s2.charAt(l) - 'a';
			s2Alph[index]--;
			if (s2Alph[index] == s1Alph[index]) matches++;
			else if (s2Alph[index] == s1Alph[index] - 1) matches--;
		
		}
		return matches==26;
	}
}

        /*
        HashMap<Character, Integer> hm = new HashMap<>();
		
		for (int i = 0; i < s1.length(); i++) {
			char c = s1.charAt(i);
			hm.put(c, hm.getOrDefault(c, 1));
		}
		HashMap<Character, Integer> counter = new HashMap<>();
		int l = 0;
		for (int r = 0; r < s2.length(); r++) {
			char c = s2.charAt(r);
			if (hm.containsKey(c)) {
				if (!counter.containsKey(c)) {
					counter.put(c, 1);
				} else {
					int value;
					counter.replace(c, (value = counter.get(c) + 1));
					if (value > hm.get(c)) {
						l = r;
						counter = new HashMap<>();
					}
				}
			} else {
                l++;
                counter = new HashMap<>();
            }
			
		}
		
		for (Map.Entry<Character, Integer> entry : hm.entrySet()) {
			char s = entry.getKey();
			int v = entry.getValue();
			if (!counter.containsKey(s) || counter.get(s) != v) {
				return false;
			}
		}
		return true;
	
    }
}
*/
