class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int level = x;
        while (t > 0 && level < 100) {
            if (level < 70) {
                if (t >= fastRate) {
                    t -= fastRate;
                    level++;
                } else {
                    break;
                }
            } else {
                if (t >= slowRate) {
                    t -= slowRate;
                    level++;
                } else {
                    break;
                }
            }
        }
        
        return level;
    }
}
