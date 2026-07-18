import java.util.Scanner;

public class StudentGradeManagementSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] names = new String[5];
        int[][] grades = new int[5][3];

        // Input
        for (int i = 0; i < 5; i++) {

            System.out.print("Enter student " + (i + 1) + " name: ");
            names[i] = input.nextLine();

            for (int j = 0; j < 3; j++) {

                while (true) {

                    System.out.print("Enter subject " + (j + 1) + " grade: ");
                    grades[i][j] = input.nextInt();

                    if (grades[i][j] >= 0 && grades[i][j] <= 100)
                        break;

                    System.out.println("Invalid grade!");
                }
            }

            input.nextLine();
        }

        int choice;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Show All Students Names");
            System.out.println("2. Show All Students Grades");
            System.out.println("3. Search Student By Name");
            System.out.println("4. Count Passed Students");
            System.out.println("5. Average For Each Subject");
            System.out.println("6. Highest Grade In Each Subject");
            System.out.println("7. Display Letter Grades");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:

                    for (int i = 0; i < 5; i++)
                        System.out.println(names[i]);

                    break;

                case 2:

                    for (int i = 0; i < 5; i++) {

                        System.out.print(names[i] + ": ");

                        for (int j = 0; j < 3; j++)
                            System.out.print(grades[i][j] + " ");

                        System.out.println();
                    }

                    break;

                case 3:

                    System.out.print("Enter student name: ");
                    String search = input.nextLine();

                    boolean found = false;

                    for (int i = 0; i < 5; i++) {

                        if (names[i].equalsIgnoreCase(search)) {

                            System.out.print("Grades: ");

                            for (int j = 0; j < 3; j++)
                                System.out.print(grades[i][j] + " ");

                            System.out.println();
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Student not found.");

                    break;

                case 4:

                    int passed = 0;

                    for (int i = 0; i < 5; i++) {

                        double avg = (grades[i][0] + grades[i][1] + grades[i][2]) / 3.0;

                        if (avg >= 50)
                            passed++;
                    }

                    System.out.println("Passed Students = " + passed);

                    break;

                case 5:

                    for (int j = 0; j < 3; j++) {

                        int sum = 0;

                        for (int i = 0; i < 5; i++)
                            sum += grades[i][j];

                        System.out.println("Average of Subject " + (j + 1) + " = " + (sum / 5.0));
                    }

                    break;

                case 6:

                    for (int j = 0; j < 3; j++) {

                        int max = grades[0][j];

                        for (int i = 1; i < 5; i++) {

                            if (grades[i][j] > max)
                                max = grades[i][j];
                        }

                        System.out.println("Highest Grade in Subject " + (j + 1) + " = " + max);
                    }

                    break;

                case 7:

                    for (int i = 0; i < 5; i++) {

                        System.out.println(names[i]);

                        for (int j = 0; j < 3; j++) {

                            char grade;

                            if (grades[i][j] >= 85)
                                grade = 'A';
                            else if (grades[i][j] >= 75)
                                grade = 'B';
                            else if (grades[i][j] >= 65)
                                grade = 'C';
                            else if (grades[i][j] >= 50)
                                grade = 'D';
                            else
                                grade = 'F';

                            System.out.println("Subject " + (j + 1) + ": " + grade);
                        }

                        System.out.println();
                    }

                    break;

                case 0:

                    System.out.println("Good Bye!");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

        input.close();
    }
}