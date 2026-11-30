import java.util.*;

class Solution {
    public List<Integer> spiralOrder(int[][] mat) {

        int m = mat.length;
        int n = mat[0].length;

        int srow = 0, scol = 0;
        int erow = m - 1, ecol = n - 1;

        List<Integer> ans = new ArrayList<>();

        while (srow <= erow && scol <= ecol) {

            // Top
            for (int j = scol; j <= ecol; j++) {
                ans.add(mat[srow][j]);
            }

            // Right
            for (int i = srow + 1; i <= erow; i++) {
                ans.add(mat[i][ecol]);
            }

            // Bottom
            if (srow < erow) {
                for (int j = ecol - 1; j >= scol; j--) {
                    ans.add(mat[erow][j]);
                }
            }

            // Left
            if (scol < ecol) {
                for (int i = erow - 1; i > srow; i--) {
                    ans.add(mat[i][scol]);
                }
            }

            // Update boundaries
            srow++;
            scol++;
            erow--;
            ecol--;
        }

        return ans;
    }
}