class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        int covered = 0;
        int additions = 0;
        int i = 0;

        while (i < n) {
            covered += diff[i];
            if (covered > 0) {
                i++;
                continue;
            }

            int pos = Math.min(n - 1, i + 1);
            additions++;
            int nextIdx = Math.min(n, pos + 2);
            for (int k = i + 1; k < nextIdx; k++) {
                covered += diff[k];
            }
            i = nextIdx;
        }

        return additions;
    }
}