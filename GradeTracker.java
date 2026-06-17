import java.util.ArrayList;

public class GradeTracker {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(String name, double marks) {
        students.add(new Student(name, marks));
        System.out.println("\nStudent added successfully.\n");
    }

    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("\nNo student records available.\n");
            return;
        }

        System.out.println("\n------------------------------------------------------");
        System.out.printf("%-20s %-10s %-10s\n", "Student", "Marks", "Grade");
        System.out.println("------------------------------------------------------");

        for (Student s : students) {
            System.out.println(s);
        }

        System.out.println("------------------------------------------------------");
    }

    public double calculateAverage() {

        if (students.isEmpty())
            return 0;

        double sum = 0;

        for (Student s : students) {
            sum += s.getMarks();
        }

        return sum / students.size();
    }

    public Student highestStudent() {

        if (students.isEmpty())
            return null;

        Student highest = students.get(0);

        for (Student s : students) {
            if (s.getMarks() > highest.getMarks()) {
                highest = s;
            }
        }

        return highest;
    }

    public Student lowestStudent() {

        if (students.isEmpty())
            return null;

        Student lowest = students.get(0);

        for (Student s : students) {
            if (s.getMarks() < lowest.getMarks()) {
                lowest = s;
            }
        }

        return lowest;
    }

    public void displayStatistics() {

        if (students.isEmpty()) {
            System.out.println("\nNo records available.\n");
            return;
        }

        Student highest = highestStudent();
        Student lowest = lowestStudent();

        System.out.println("\n========= CLASS REPORT =========");

        System.out.println("Total Students : " + students.size());

        System.out.printf("Average Marks  : %.2f\n", calculateAverage());

        System.out.println("Highest Marks  : " + highest.getName()
                + " (" + highest.getMarks() + ")");

        System.out.println("Lowest Marks   : " + lowest.getName()
                + " (" + lowest.getMarks() + ")");

        System.out.println("================================\n");
    }

    public void searchStudent(String name) {

        for (Student s : students) {

            if (s.getName().equalsIgnoreCase(name)) {

                System.out.println("\nStudent Found");
                System.out.println("--------------------------");
                System.out.println("Name  : " + s.getName());
                System.out.println("Marks : " + s.getMarks());
                System.out.println("Grade : " + s.getGrade());
                System.out.println();

                return;
            }
        }

        System.out.println("\nStudent not found.\n");
    }

    public void sortByMarksDescending() {

        for (int i = 0; i < students.size() - 1; i++) {

            for (int j = i + 1; j < students.size(); j++) {

                if (students.get(i).getMarks() < students.get(j).getMarks()) {

                    Student temp = students.get(i);
                    students.set(i, students.get(j));
                    students.set(j, temp);
                }
            }
        }

        System.out.println("\nStudents sorted by marks.\n");
    }
}