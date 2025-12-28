import java.util.*;

// Class to represent each student
class Student {
    private int regNo;
    private String name;
    private double performance;

    // Constructor
    public Student(int regNo, String name, double performance) {
        this.regNo = regNo;
        this.name = name;
        this.performance = performance;
    }

    // Getters
    public int getRegNo() {
        return regNo;
    }

    public String getName() {
        return name;
    }

    public double getPerformance() {
        return performance;
    }

    // Display student details
    public void display() {
        System.out.printf("%-10d %-15s %-10.2f%n", regNo, name, performance);
    }
}

// Comparator for sorting
class SortByPerformance implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        // Descending order of performance
        if (s2.getPerformance() > s1.getPerformance())
            return 1;
        else if (s2.getPerformance() < s1.getPerformance())
            return -1;
        else
            // If same performance, sort by regNo ascending
            return Integer.compare(s1.getRegNo(), s2.getRegNo());
    }
}

public class StudentPerformance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        ArrayList<Student> students = new ArrayList<>();
        HashSet<Integer> regNumbers = new HashSet<>(); // to check duplicates

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of student " + (i + 1) + ":");

            // Validate registration number (no duplicates)
            int regNo;
            while (true) {
                System.out.print("Registration Number: ");
                regNo = sc.nextInt();
                sc.nextLine(); // consume newline
                if (regNumbers.contains(regNo)) {
                    System.out.println("❌ Registration number already exists! Enter a unique one.");
                } else {
                    regNumbers.add(regNo);
                    break;
                }
            }

            // Validate name (only alphabets and spaces)
            String name;
            while (true) {
                System.out.print("Name: ");
                name = sc.nextLine();
                if (name.matches("[a-zA-Z ]+")) {
                    break;
                } else {
                    System.out.println("❌ Invalid name! Enter alphabets only.");
                }
            }

            // Validate performance (0 to 100)
            double performance;
            while (true) {
                System.out.print("Performance Marks(between 500): ");
                performance = sc.nextDouble();
                if (performance >= 0 && performance <= 500) {
                    break;
                } else {
                    System.out.println(" Invalid marks! Enter between 0 and 500.");
                }
            }

            students.add(new Student(regNo, name, performance));
        }

        // Sort using custom comparator
        Collections.sort(students, new SortByPerformance());

        // Display sorted list
        System.out.println("\nStudents sorted by performance (Descending):");
        System.out.printf("%-10s %-15s %-10s%n", "RegNo", "Name", "Performance");
        System.out.println("------------------------------------------");

        for (Student s : students) {
            s.display();
        }

        sc.close();
    }
}