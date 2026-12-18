class Solution {
    public int evalRPN(String[] tokens) {
        int[] stack = new int[tokens.length];
        int top = -1;

        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];

            if (token.length() == 1 && isOperator(token.charAt(0))) {
                int b = stack[top--];
                int a = stack[top--];
                char op = token.charAt(0);

                if (op == '+') {
                    stack[++top] = a + b;
                } else if (op == '-') {
                    stack[++top] = a - b;
                } else if (op == '*') {
                    stack[++top] = a * b;
                } else {
                    stack[++top] = a / b;
                }
            } else {
                stack[++top] = parseIntManual(token);
            }
        }

        return stack[0];
    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private int parseIntManual(String s) {
        int i = 0;
        int sign = 1;
        if (s.charAt(0) == '-') {
            sign = -1;
            i = 1;
        } else if (s.charAt(0) == '+') {
            i = 1;
        }

        int value = 0;
        while (i < s.length()) {
            value = value * 10 + (s.charAt(i) - '0');
            i++;
        }

        return sign * value;
    }
}