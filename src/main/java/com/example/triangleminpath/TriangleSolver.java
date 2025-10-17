package com.example.triangleminpath;

import java.util.ArrayList;
import java.util.List;

/**
 * DP снизу-вверх с восстановлением пути.
 */
public class TriangleSolver {
    public static class Result {
        public final int sum;
        public final List<Integer> path;

        public Result(int sum, List<Integer> path) {
            this.sum = sum;
            this.path = path;
        }
    }

    public static Result minPathSum(List<List<Integer>> triangle) {
        if (triangle == null || triangle.isEmpty() || triangle.get(0).isEmpty()) {
            return new Result(0, List.of());
        }
        int n = triangle.size();
        // dp — копия сумм снизу-вверх; nextIdx хранит выбор следующего j
        int[][] dp = new int[n][];
        int[][] nextIdx = new int[n][];
        for (int i = 0; i < n; i++) {
            int len = triangle.get(i).size();
            dp[i] = new int[len];
            nextIdx[i] = new int[len];
            for (int j = 0; j < len; j++) {
                dp[i][j] = triangle.get(i).get(j);
                nextIdx[i][j] = -1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            for (int j = 0; j < triangle.get(i).size(); j++) {
                int down = dp[i + 1][j];
                int diag = dp[i + 1][j + 1];
                if (down <= diag) {
                    dp[i][j] += down;
                    nextIdx[i][j] = j;
                } else {
                    dp[i][j] += diag;
                    nextIdx[i][j] = j + 1;
                }
            }
        }

        // восстановление пути
        List<Integer> path = new ArrayList<>();
        int j = 0;
        for (int i = 0; i < n - 1; i++) {
            path.add(triangle.get(i).get(j));
            j = nextIdx[i][j];
        }
        path.add(triangle.get(n - 1).get(j));
        return new Result(dp[0][0], path);
    }
}
