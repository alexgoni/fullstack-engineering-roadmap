package stage01.part01.day07;

public class GradeDemo {
    public static void main(String[] args) {
        int score = 87;

        if (score >= 90) {
            System.out.println("grade = A");
        } else if (score >= 80) {
            System.out.println("grade = B");
        } else if (score >= 70) {
            System.out.println("grade = C");
        } else {
            System.out.println("grade = F");
        }
    }
}
