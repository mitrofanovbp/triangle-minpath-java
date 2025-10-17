package com.example.triangleminpath;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TriangleSolverTest {
    @Test
    void example1() {
        List<List<Integer>> tri = List.of(
                List.of(2),
                List.of(3, 4),
                List.of(6, 5, 7),
                List.of(4, 1, 8, 3)
        );
        TriangleSolver.Result r = TriangleSolver.minPathSum(tri);
        assertEquals(11, r.sum);
        assertEquals(List.of(2, 3, 5, 1), r.path);
    }

    @Test
    void example2() {
        List<List<Integer>> tri = List.of(
                List.of(-1),
                List.of(2, 3),
                List.of(1, -1, -3),
                List.of(4, 2, 1, 3)
        );
        TriangleSolver.Result r = TriangleSolver.minPathSum(tri);
        assertEquals(0, r.sum);
        assertEquals(List.of(-1, 3, -3, 1), r.path);
    }
}
