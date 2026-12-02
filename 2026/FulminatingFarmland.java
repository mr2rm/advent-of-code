import java.util.Scanner;

public class FulminatingFarmland {
    private static final String COLORS = "roygbv";

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (scanner.hasNextLine()) {
                String program = scanner.nextLine();

                int totalDistance = 0;
                int currentIndex = 0;
                for (char color : program.toCharArray()) {
                    do {
                        currentIndex = (currentIndex + 1) % COLORS.length();
                        totalDistance++;
                    } while (COLORS.charAt(currentIndex) != color);
                }

                System.out.println(totalDistance);
            }
        }
    }
}
