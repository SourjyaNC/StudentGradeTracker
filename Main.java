import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GradeTracker tracker = new GradeTracker();

        while (true) {

            System.out.println("==========================================");
            System.out.println("      STUDENT GRADE TRACKER");
            System.out.println("==========================================");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Display Statistics");
            System.out.println("4. Search Student");
            System.out.println("5. Sort Students by Marks");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student Name : ");
                    String name = sc.nextLine();

                    double marks;

                    while (true) {

                        System.out.print("Enter Marks (0-100) : ");
                        marks = sc.nextDouble();

                        if (marks >= 0 && marks <= 100)
                            break;

                        System.out.println("Invalid marks. Try Again.");
                    }

                    sc.nextLine();

                    tracker.addStudent(name, marks);

                    break;

                case 2:

                    tracker.displayStudents();

                    break;

                case 3:

                    tracker.displayStatistics();

                    break;

                case 4:

                    System.out.print("Enter Student Name : ");

                    String search = sc.nextLine();

                    tracker.searchStudent(search);

                    break;

                case 5:

                    tracker.sortByMarksDescending();

                    tracker.displayStudents();

                    break;

                case 6:

                    System.out.println("\nThank You!");

                    sc.close();

                    System.exit(0);

                    break;

                default:

                    System.out.println("\nInvalid Choice.\n");
            }

        }

    }

}