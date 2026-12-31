class Solution {
    public int findCenter(int[][] edges) {
        int max = edges[0][0];
        int count = 0;
        int r = edges.length;
        int c = edges[0].length;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (edges[i][j] == max) {
                    count++;
                } else if (count < 0) {
                    max = edges[i][j];
                } else {
                    count--;
                }
            }
        }

        return max;
    }
}