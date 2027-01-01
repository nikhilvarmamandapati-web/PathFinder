
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("             PATHFINDER");
        System.out.println("    Smart Education and Career Guidance");
        System.out.println("======================================");

        System.out.print("\nEnter your name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            sc.close();
            return;
        }

        int age;

        while (true) {
            System.out.print("Enter your age: ");

            try {
                age = Integer.parseInt(sc.nextLine());

                if (age > 0 && age <= 100) {
                    break;
                }

                System.out.println("Enter a valid age.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter age using numbers.");
            }
        }

        int choice;

        while (true) {
            System.out.println("\nSelect your education level:");
            System.out.println("1. Completed 10th");
            System.out.println("2. Completed Intermediate");
            System.out.println("3. Currently pursuing Engineering");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                if (choice >= 1 && choice <= 3) {
                    break;
                }

                System.out.println("Please enter 1, 2 or 3.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
            }
        }

        String educationLevel;

        if (choice == 1) {
            educationLevel = "10th";
        } else if (choice == 2) {
            educationLevel = "Intermediate";
        } else {
            educationLevel = "Engineering";
        }

        Student student =
                new Student(name, age, educationLevel);

        student.displayDetails();

        if (choice == 1) {

            After10th.showOptions();

        } else if (choice == 2) {

            System.out.print("\nEnter your Intermediate stream (MPC/BIPC/MEC/CEC/HEC): ");
            String stream = sc.nextLine().trim();

            System.out.print("Enter your interests: ");
            String interest = sc.nextLine().trim();

            AfterIntermediate.recommendCourses(stream, interest);

        } else {

            System.out.print("\nEnter your engineering branch (CSE/ECE/EEE/Mechanical/Civil): ");
            String branch = sc.nextLine().trim();

            EngineeringGuidance.showOptions(branch);
        }

        System.out.println("\nThank you for using PathFinder!");
        System.out.println("Explore your future with confidence.");

        sc.close();
    }
}
