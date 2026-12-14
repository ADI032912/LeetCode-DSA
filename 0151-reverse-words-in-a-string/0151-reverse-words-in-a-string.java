class Solution {
    public String reverseWords(String s) {
        int n = s.length();
        StringBuilder out = new StringBuilder(n);
        int i = n - 1;

        while (i >= 0) {
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }
            if (i < 0) {
                break;
            }

            int end = i;
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }

            if (out.length() > 0) {
                out.append(' ');
            }

            for (int start = i + 1; start <= end; start++) {
                out.append(s.charAt(start));
            }
        }

        return out.toString();
    }
}