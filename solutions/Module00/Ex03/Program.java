import java.util.ArrayList;
import java.util.Scanner;

public class Program {
    private static final int MAX_WEEKS = 18;
    private static final String EXIT_CODE = "42";

    private static void printProgress(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print("=");
        }
        System.out.println(">");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> weeklyMinGrades = new ArrayList<>();
        int currentWeek = 1;

        while (currentWeek <= MAX_WEEKS) {
            String line = scanner.nextLine();

            if (line.equals(EXIT_CODE)) {
                break;
            }

            if (!line.equals("Week " + currentWeek)) {
                System.err.println("IllegalArgument");
                System.exit(-1);
            }

            int minGrade = 9;

            for (int i = 0; i < 5; i++) {
                if (!scanner.hasNextInt()) {
                    System.err.println("IllegalArgument");
                    System.exit(-1);
                }

                int grade = scanner.nextInt();
                if (grade < 1 || grade > 9) {
                    System.err.println("IllegalArgument");
                    System.exit(-1);
                }

                if (grade < minGrade) {
                    minGrade = grade;
                }
            }

            scanner.nextLine(); // consume the rest of the line
            weeklyMinGrades.add(minGrade);
            currentWeek++;
        }

        for (int i = 0; i < weeklyMinGrades.size(); i++) {
            System.out.print("Week " + (i + 1) + " ");
            printProgress(weeklyMinGrades.get(i));
        }

        System.exit(0);
    }
}

