class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int n = s.length();

        for (int i = 0; i < n; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Manual insertion sort on the fixed 26-element frequency array
        for (int i = 1; i < 26; i++) {
            int key = freq[i];
            int j = i - 1;
            while (j >= 0 && freq[j] > key) {
                freq[j + 1] = freq[j];
                j--;
            }
            freq[j + 1] = key;
        }

        int distinct = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        int toRemove = distinct - k;
        int deletions = 0;
        for (int i = 0; i < 26 && toRemove > 0; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                toRemove--;
            }
        }

        return deletions;
    }
}