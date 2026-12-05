class Solution {
    public String resultingString(String s) {
       int n = s.length();
        char[] stack = new char[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (top >= 0 && isCircularConsecutive(stack[top], c)) {
                top--;
            } else {
                stack[++top] = c;
            }
        }

        return new String(stack, 0, top + 1);
    }
   private boolean isCircularConsecutive(char a, char b) {
        int diff = a - b;
        if (diff < 0) {
            diff = -diff;
        }
        return diff == 1 || diff == 25;
    }
}