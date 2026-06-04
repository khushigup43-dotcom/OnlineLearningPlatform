import java.util.Scanner;

class Course {
    int courseId;
    String courseName;
    double fee;

    Course(int courseId, String courseName, double fee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.fee = fee;
    }

    double calculateFee() {
        return fee;
    }
}

class ProgrammingCourse extends Course {
    ProgrammingCourse(int id, String name, double fee) {
        super(id, name, fee);
    }

    double calculateFee() {
        return fee - fee * 0.10;
    }
}

class DesignCourse extends Course {
    DesignCourse(int id, String name, double fee) {
        super(id, name, fee);
    }

    double calculateFee() {
        return fee - fee * 0.05;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Programming Course");
        System.out.println("2. Design Course");
        System.out.println("3. Both Courses");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch(choice) {

            case 1:
                System.out.print("Enter Course ID: ");
                int pid = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Course Name: ");
                String pname = sc.nextLine();

                System.out.print("Enter Fee: ");
                double pfee = sc.nextDouble();

                ProgrammingCourse p =
                    new ProgrammingCourse(pid, pname, pfee);

                System.out.println("Fee after 10% Discount: "
                                   + p.calculateFee());
                break;

            case 2:
                System.out.print("Enter Course ID: ");
                int did = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Course Name: ");
                String dname = sc.nextLine();

                System.out.print("Enter Fee: ");
                double dfee = sc.nextDouble();

                DesignCourse d =
                    new DesignCourse(did, dname, dfee);

                System.out.println("Fee after 5% Discount: "
                                   + d.calculateFee());
                break;

            case 3:
                System.out.println("Enter Programming Course Details:");
                // Take Programming Course Input

                System.out.println("Enter Design Course Details:");
                // Take Design Course Input

                System.out.println("Display both fees");
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}