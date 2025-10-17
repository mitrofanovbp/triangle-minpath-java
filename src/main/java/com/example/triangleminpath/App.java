package com.example.triangleminpath;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * CLI: чтение JSON-треугольника и вывод минимальной суммы,
 * при --show-path выводит и путь.
 */
public class App {
    public static void main(String[] args) throws IOException {
        String file = null;
        boolean showPath = false;

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-f":
                case "--file":
                    if (i + 1 >= args.length) {
                        System.err.println("Missing value for " + args[i]);
                        System.exit(2);
                    }
                    file = args[++i];
                    break;
                case "--show-path":
                    showPath = true;
                    break;
                default:
                    System.err.println("Unknown arg: " + args[i]);
                    System.err.println("Usage: -f FILE [--show-path]");
                    System.exit(2);
            }
        }

        List<List<Integer>> triangle;
        if (file == null) {
            System.err.println("Specify input file with -f/--file (JSON).");
            System.exit(2);
            return;
        } else {
            ObjectMapper mapper = new ObjectMapper();
            triangle = mapper.readValue(new File(file), new TypeReference<List<List<Integer>>>() {
            });
        }

        TriangleSolver.Result res = TriangleSolver.minPathSum(triangle);
        System.out.println(res.sum);
        if (showPath) {
            String pathStr = res.path.stream().map(String::valueOf).collect(Collectors.joining(" -> "));
            System.out.println("path: " + pathStr);
        }
    }
}
