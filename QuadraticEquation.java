import java.util.*;

public class QuadraticEquation {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        double a = 1;
        double b = -5;
        double c = 6;
        
        double d = b*b - 4*a*c;
        System.out.println("Discriminant: " + d);

        if (a == 0) {
            System.out.println("Not a Quadratic Equation");
        }
        else if (d > 0) {
            double r1 = (-b + Math.sqrt(d)) / (2*a);
            double r2 = (-b - Math.sqrt(d)) / (2*a);
            System.out.println("Nature: Two Real Roots");
            System.out.printf("Root 1: %.2f\n", r1);
            System.out.printf("Root 2: %.2f\n", r2);
        }
        else if (d == 0) {
            double r = -b / (2.0*a);
            System.out.println("Nature: One Repeated Real Root");
            System.out.printf("Root: %.2f\n", r);
        }
        else {
            System.out.println("Complex (No Real Roots)");
        }
    }
}
