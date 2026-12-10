
class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        ArrayList<Integer> res = new ArrayList<>();

        if (s.length() < p.length()) {
            return res;
        }

        int countp[] = new int[26];

        for (int i = 0; i < p.length(); i++) {
            countp[p.charAt(i) - 'a']++;
        }

        for (int i = 0; i <= s.length() - p.length(); i++) {

            int counts[] = new int[26];

            for (int j = i; j < i + p.length(); j++) {
                counts[s.charAt(j) - 'a']++;
            }

            if (Arrays.equals(countp, counts)) {
                res.add(i);
            }
        }

        return res;
    }
}
