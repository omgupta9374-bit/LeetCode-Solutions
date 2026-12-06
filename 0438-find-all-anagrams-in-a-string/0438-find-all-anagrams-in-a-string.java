
class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> ans = new ArrayList<>();

        int n = s.length();
        int m = p.length();

        if (m > n) return ans;

        int[] freq = new int[26];

        // Store frequency of characters in p
        for (int i = 0; i < m; i++) {
            freq[p.charAt(i) - 'a']++;
        }

        int i = 0;

        for (int j = 0; j < n; j++) {

            // Add current character
            freq[s.charAt(j) - 'a']--;

            // Window size exceeds p.length()
            if (j - i + 1 > m) {
                freq[s.charAt(i) - 'a']++;
                i++;
            }

            // Check if current window is an anagram
            if (j - i + 1 == m) {

                boolean isAnagram = true;

                for (int k = 0; k < 26; k++) {
                    if (freq[k] != 0) {
                        isAnagram = false;
                        break;
                    }
                }

                if (isAnagram) {
                    ans.add(i);
                }
            }
        }

        return ans;
    }
}
