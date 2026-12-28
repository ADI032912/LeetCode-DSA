class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = i - v;
                if (l < 0) {
                    l = 0;
                }
                int r = i + v;
                if (r >= n) {
                    r = n - 1;
                }
                diff[l]++;
                diff[r + 1]--;
            }
        }

        int coverage = 0;
        int darkRun = 0;
        int addedBulbs = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];
            if (coverage == 0) {
                darkRun++;
            } else if (darkRun > 0) {
                addedBulbs += (darkRun + 2) / 3;
                darkRun = 0;
            }
        }

        if (darkRun > 0) {
            addedBulbs += (darkRun + 2) / 3;
        }

        return addedBulbs;
    }
}