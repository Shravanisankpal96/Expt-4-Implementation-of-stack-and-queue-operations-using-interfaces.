import java.util.Scanner;
class Student {
    protected int rollNo;

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public int getRollNo() {
        return rollNo;
    }
}
class Test extends Student {
    protected int sub1, sub2;

    public void setMarks(int sub1, int sub2) {
        this.sub1 = sub1;
        this.sub2 = sub2;
    }

    public void getMarks() {
        System.out.println("Subject 1 Marks: " + sub1);
        System.out.println("Subject 2 Marks: " + sub2);
    }
}
interface Sports {
    int sMarks = 0;   // interface variable (constant)

    void setSportsMarks(int marks);
}
class Result extends Test implements Sports {

    private int sportsMarks;

    public void setSportsMarks(int marks) {
        this.sportsMarks = marks;
    }

    public void displayResult() {
        int total = sub1 + sub2 + sportsMarks;

        System.out.println("\n----- Result -----");
        System.out.println("Roll Number: " + getRollNo());
        getMarks();
        System.out.println("Sports Marks: " + sportsMarks);
        System.out.println("Total Marks: " + total);
    }
}
public class ResultTest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Result r = new Result();

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        r.setRollNo(roll);

        System.out.print("Enter Subject 1 Marks: ");
        int m1 = sc.nextInt();

        System.out.print("Enter Subject 2 Marks: ");
        int m2 = sc.nextInt();

        r.setMarks(m1, m2);

        System.out.print("Enter Sports Marks: ");
        int sm = sc.nextInt();
        r.setSportsMarks(sm);

        r.displayResult();

        sc.close();
    }
}