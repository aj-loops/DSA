class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();

        int lft = 0;
        int max = 0;
        for (int rit = 0; rit < s.length(); rit++) {

            while (set.contains(s.charAt(rit))) {
                set.remove(s.charAt(lft));
                lft++;
            }
            set.add(s.charAt(rit));

            max = Math.max(max, rit - lft + 1);
        }

        return max;
    }
}