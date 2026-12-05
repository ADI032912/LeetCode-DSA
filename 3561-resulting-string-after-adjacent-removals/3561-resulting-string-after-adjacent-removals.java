class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s.length());

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int len = sb.length();
            if (len > 0 && isCircularConsecutive(sb.charAt(len - 1), c)) {
                sb.deleteCharAt(len - 1);
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }
    private boolean isCircularConsecutive(char a, char b) {
        int diff = a - b;
        if (diff < 0) {
            diff = -diff;
        }
        return diff == 1 || diff == 25;
    }
}