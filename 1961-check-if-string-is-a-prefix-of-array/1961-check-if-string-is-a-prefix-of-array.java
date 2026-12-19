class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int idx = 0;

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            int wordLen = word.length();

            for (int j = 0; j < wordLen; j++) {
                if (idx == n || s.charAt(idx) != word.charAt(j)) {
                    return false;
                }
                idx++;
            }

            if (idx == n) {
                return true;
            }
        }

        return false;
    }
}