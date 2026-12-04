class Solution {
    public int minArrows(int[][] balloons) {
        if (balloons == null || balloons.length == 0) {
            return 0;
        }
        java.util.Arrays.sort(balloons, new java.util.Comparator<int[]>() {
            public int compare(int[] a, int[] b) {
                if (a[1] < b[1]) return -1;
                if (a[1] > b[1]) return 1;
                return 0;
            }
        });
        int arrows = 1;
        long arrowPos = balloons[0][1];
        for (int i = 1; i < balloons.length; i++) {
            if (balloons[i][0] > arrowPos) {
                arrows++;
                arrowPos = balloons[i][1];
            }
        }
        return arrows;
    }
}