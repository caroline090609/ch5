import java.util.Scanner;
public class Quadratic {
    public static void main(String arngs[]){
        Scanner in = new Scanner(System.in);
        int a, b, c;
        System.out.print("Enter an integer a for the quadratic: ");
        a = in.nextInt();
        System.out.print("Enter an integer b for the quadratic: ");
        b = in.nextInt();
        System.out.print("Enter an integer c for the quadratic: ");
        c = in.nextInt();
        
        double squareRoot = Math.pow(b, 2) - 4 * a * c;
        double ans;
        
        if (a == 0){
            System.out.print("Error: a cannot be 0 --> no solution");
        } else if (squareRoot < 0){
            System.out.print("Error: square root cannot be negative --> no solution");
        } else if (squareRoot == 0){
             ans = -b / (2 * a);
             System.out.print("x = " + ans);
        } else {
            ans = (-b + Math.sqrt(squareRoot)) / (2 * a);
            System.out.printf("x = %.2f \n", ans);
            ans = (-b - Math.sqrt(squareRoot)) / (2 * a);
            System.out.printf("x = %.2f ", ans);
        }
       
    }
}
