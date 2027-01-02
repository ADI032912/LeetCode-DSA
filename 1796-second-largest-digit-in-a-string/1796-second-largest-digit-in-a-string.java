class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                int d = c - '0';
                if (d > largest) {
                    secondLargest = largest;
                    largest = d;
                } else if (d < largest && d > secondLargest) {
                    secondLargest = d;
                }
            }
        }
        return secondLargest;
    }
}