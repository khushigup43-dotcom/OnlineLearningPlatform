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

    ProgrammingCourse(int courseId, String courseName, double fee) {
        super(courseId, courseName, fee);
    }

    double calculateFee() {
        return fee - (fee * 0.10); // 10% discount
    }
}

class DesignCourse extends Course {

    DesignCourse(int courseId, String courseName, double fee) {
        super(courseId, courseName, fee);
    }

    double calculateFee() {
        return fee - (fee * 0.05); // 5% discount
    }
}

public class OnlineLearningPlatform {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Programming Course ID: ");
        int pid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Programming Course Name: ");
        String pname = sc.nextLine();

        System.out.print("Enter Programming Course Fee: ");
        double pfee = sc.nextDouble();

        ProgrammingCourse p = new ProgrammingCourse(pid, pname, pfee);

        System.out.print("\nEnter Design Course ID: ");
        int did = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Design Course Name: ");
        String dname = sc.nextLine();

        System.out.print("Enter Design Course Fee: ");
        double dfee = sc.nextDouble();

        DesignCourse d = new DesignCourse(did, dname, dfee);

        System.out.println("\nProgramming Course Fee after 10% Discount: " + p.calculateFee());
        System.out.println("Design Course Fee after 5% Discount: " + d.calculateFee());

        sc.close();
    }
}