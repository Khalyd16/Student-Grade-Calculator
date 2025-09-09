import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StudentManager manager = new StudentManager();

        manager.loadFromFile("students.txt");

        boolean running = true;
        while(running) {
            System.out.println("\n=== Menu ===");
            System.out.println("1. Add a Student");
            System.out.println("2. View all Students");
            System.out.println("3. View Top Performer");
            System.out.println("4. view Lowest Performer");
            System.out.println("5. View Average score");
            System.out.println("6. Save Data to File");
            System.out.println("7. Exit");
            System.out.println("Chose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:     // Add a Student
                    System.out.println("Enter Student name: ");
                    String name = scanner.nextLine();
                    System.out.println("Enter Student score: ");
                    double score = scanner.nextDouble();

                    scanner.nextLine();

                    manager.addStudent(name, score);
                    System.out.println("Student added");
                    break;

                case 2:     //View all students
                    System.out.println("\n=== All Students ===");

                    manager.printAllStudents();
                    break;

                case 3:
                    var topStudent = manager.findTopPerformer();
                    if (topStudent != null) {
                        System.out.println("Top Performer: " + topStudent);
                    } else {
                        System.out.println("No Student added yet.");
                    }
                    break;

                case 4:
                    var lowestStudent = manager.findLowestPerformer();
                    if (lowestStudent != null) {
                        System.out.println("Lowest Performer: " + lowestStudent);
                    } else {
                        System.out.println("No Student added yet.");
                    }
                    break;

                case 5:
                    double average = manager.calculateAverageScore();
                    System.out.printf("Average: %2f ", average);
                    break;

                case 6:
                    manager.saveToFile("students.txt");
                    break;

                case 7:      //Exit
                    System.out.println("Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid Choice. Please from option 1-5");
            }
        }

    }
}
