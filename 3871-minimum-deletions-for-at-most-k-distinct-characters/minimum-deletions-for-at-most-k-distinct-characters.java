class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) freq[c - 'a']++;

        Arrays.sort(freq); // zeros come first, then ascending frequencies

        int distinct = 0;
        for (int f : freq) if (f > 0) distinct++;

        if (distinct <= k) return 0;

        int toRemove = distinct - k;
        int deletions = 0;
        for (int i = 0; i < 26 && toRemove > 0; i++) {
            if (freq[i] == 0) continue;
            deletions += freq[i];
            toRemove--;
        }
        return deletions;
    }
}