import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class DustyShed {
    public static void main(String[] args) {
        HashMap<Integer, Integer> occurrences = new HashMap<>();

        try (Scanner scanner = new Scanner(System.in)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                int id = Integer.parseInt(line);

                occurrences.putIfAbsent(id, 0);
                int currentValue = occurrences.get(id);
                occurrences.put(id, currentValue + 1);
            }
        }

        var rankedOccurrences = new ArrayList<>(occurrences.entrySet());
        rankedOccurrences.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        int result = 1;
        for (int i = 0; i < 3; i++) {
            result *= rankedOccurrences.get(i).getKey();
        }
        System.out.println(result);
    }
}
