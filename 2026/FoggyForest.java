import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FoggyForest {
    private static final char TREE = '#';

    private static char getCell(List<String> map, int row, int col) {
        return map.get(row).charAt(col);
    }

    private static int countSquaresAt(List<String> map, int row, int col) {
        int rows = map.size();
        int cols = map.get(0).length();
        int counter = 0;
        for (int side = 1; side < Math.min(rows - row, cols - col); side++) {
            char topRight = getCell(map, row, col + side);
            char bottomLeft = getCell(map, row + side, col);
            char bottomRight = getCell(map, row + side, col + side);
            if (topRight == TREE && bottomLeft == TREE && bottomRight == TREE) {
                counter++;
            }
        }
        return counter;
    }

    private static long countSquares(List<String> map) {
        int rows = map.size();
        int cols = map.get(0).length();
        long counter = 0;
        for (int i = 0; i < rows - 1; i++) {
            for (int j = 0; j < cols - 1; j++) {
                if (getCell(map, i, j) == TREE) {
                    counter += countSquaresAt(map, i, j);
                }
            }
        }
        return counter;
    }

    private static List<String> readInput() {
        List<String> map = new ArrayList<>();
        try (Scanner scanner = new Scanner(System.in)) {
            while (scanner.hasNextLine()) {
                String row = scanner.nextLine();
                map.add(row);
            }
        }
        return map;
    }

    public static void main(String[] args) {
        List<String> map = readInput();
        long result = countSquares(map);
        System.out.println(result);
    }
}
