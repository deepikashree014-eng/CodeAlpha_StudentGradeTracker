import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    private static final ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Student Grade Tracker ===");
            System.out.println("1. Add Student Grade");
            System.out.println("2. View Summary Report");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addStudent(scanner);
                case "2" -> printSummaryReport();
                case "3" -> {
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                }
                default -> System.out.println("Invalid option. Please enter 1, 2, or 3.");
            }
        }

        scanner.close();
    }

    private static void addStudent(Scanner scanner) {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Enter score (0 - 100): ");
        double score;
        try {
            score = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid score. Please enter a number.");
            return;
        }

        if (score < 0 || score > 100) {
            System.out.println("Score must be between 0 and 100.");
            return;
        }

        students.add(new Student(name, score));
        System.out.println("Added " + name + " with score " + score);
    }

    private static void printSummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        double sum = 0;
        Student highest = students.get(0);
        Student lowest = students.get(0);

        System.out.println("\n--- Summary Report ---");
        System.out.printf("%-20s %10s%n", "Student Name", "Score");
        System.out.println("--------------------------------");

        for (Student s : students) {
            System.out.printf("%-20s %10.2f%n", s.getName(), s.getScore());
            sum += s.getScore();
            if (s.getScore() > highest.getScore()) {
                highest = s;
            }
            if (s.getScore() < lowest.getScore()) {
                lowest = s;
            }
        }

        double average = sum / students.size();
        System.out.println("--------------------------------");
        System.out.printf("Total Students : %d%n", students.size());
        System.out.printf("Average Score  : %.2f%n", average);
        System.out.printf("Highest Score  : %.2f (%s)%n", highest.getScore(), highest.getName());
        System.out.printf("Lowest Score   : %.2f (%s)%n", lowest.getScore(), lowest.getName());
    }
} 

