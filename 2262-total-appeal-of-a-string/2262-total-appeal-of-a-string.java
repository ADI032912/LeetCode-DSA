class Solution {
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        for (int i = 0; i < 26; i++) {
            lastPos[i] = -1;
        }

        long endingSum = 0L;
        long totalAppeal = 0L;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            endingSum += i - lastPos[ch];
            totalAppeal += endingSum;
            lastPos[ch] = i;
        }

        return totalAppeal;
    }
}