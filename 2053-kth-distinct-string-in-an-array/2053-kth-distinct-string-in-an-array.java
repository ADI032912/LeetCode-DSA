class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        Map<String, Integer> freq = new HashMap<>(n * 2);

        for (int i = 0; i < n; i++) {
            String s = arr[i];
            Integer prev = freq.putIfAbsent(s, 1);
            if (prev != null) {
                freq.put(s, prev + 1);
            }
        }

        for (int i = 0; i < n; i++) {
            String s = arr[i];
            Integer count = freq.get(s);
            if (count != null && count == 1) {
                if (--k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
}