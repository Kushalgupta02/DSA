class Solution {
    public long findPermutationDifference(String s, String t) {
        int n = s.length();
        int[] diff = new int[26];
        long ans = 0;

        for (int i = 0; i < n; i++) {
            diff[s.charAt(i) - 'a']++;
            diff[t.charAt(i) - 'a']--;

            for (int c = 0; c < 26; c++) {
                ans += Math.abs(diff[c]);
            }
        }
        return ans;
    }
}