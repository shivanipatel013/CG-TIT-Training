import java.util.*;

public class UniversityScore {
    static void calculateStanding(int m1, int m2, int m3) {

        int total = m1 + m2 + m3;
        double percentage = (total / 300.0) * 100;
        double score = percentage / 10.0;

        String standing = (m1 < 40 || m2 < 40 || m3 < 40)
                ? "Fail"
                : (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50)
                ? "First Division with Distinction"
                : (score >= 6.0)
                ? "First Division"
                : (score >= 4.0)
                ? "Pass"
                : "Fail";

        System.out.println("Percentage: " + percentage + "%");
        System.out.println("10-Point Score: " + score);
        System.out.println("Ending Standing: " + standing);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1 = 92;
        int m2 = 88;
        int m3 = 90;

        calculateStanding(m1, m2, m3);
    }
}