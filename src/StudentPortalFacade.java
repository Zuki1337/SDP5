public class StudentPortalFacade {
    private String name;
    private String email;
    private int age;
    private String group;

    public StudentPortalFacade(String name, String email, int age, String group) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.group = group;
    }

    public void showStudentProfile() {
        System.out.println("\n--- Student Profile ---");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Age: " + age);
        System.out.println("Group: " + group);
        System.out.println("-----------------------");
    }

    public void enrollInCourse(Course course) {
        System.out.println("\n" + name + " (Group: " + group + ") is enrolling in course...");
        course.deliverContent();
    }

    public void startLearning(Course course) {
        System.out.println("\n" + name + " (Group: " + group + ") is starting the course...");
        course.deliverContent();
    }

    public void completeCourse(Course course) {
        System.out.println("\n" + name + " (Group: " + group + ") is completing the course...");
        course.deliverContent();
        System.out.println("Progress tracked and notification sent to " + email + "\n");
    }
}
