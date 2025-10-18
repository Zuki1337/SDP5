import java.util.Scanner;

public class MainFacade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Welcome to the Online Learning Platform ===");

        System.out.print("Enter your full name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your email: ");
        String email = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter your group: ");
        String group = scanner.nextLine();

        StudentPortalFacade portal = new StudentPortalFacade(name, email, age, group);

        System.out.println("\nWelcome, " + name + "! Registration successful.");
        portal.showStudentProfile();

        System.out.println("\nChoose a course:");
        System.out.println("1 - Math Course");
        System.out.println("2 - Programming Course");
        int courseChoice = scanner.nextInt();

        Course course = (courseChoice == 1) ? new MathCourse() : new ProgrammingCourse();

        System.out.println("\nAdd features to your course");
        System.out.println("1 - Certificate");
        System.out.println("2 - Mentor Support");
        System.out.println("3 - Gamification");
        System.out.println("0 - None");
        scanner.nextLine();
        String[] features = scanner.nextLine().split(" ");

        for (String feature : features) {
            switch (feature) {
                case "1": course = new CertificateDecorator(course); break;
                case "2": course = new MentorSupportDecorator(course); break;
                case "3": course = new GamificationDecorator(course); break;
            }
        }

        System.out.println("\n--- " + name + "'s Course Journey ---");
        portal.enrollInCourse(course);
        portal.startLearning(course);
        portal.completeCourse(course);

        System.out.println("Thank you, " + name + "!");
        scanner.close();
    }
}
