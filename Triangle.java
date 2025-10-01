import java.util.Scanner;
public class Triangle {
    public static void main(String arngs[]){
        Scanner in = new Scanner(System.in);
        int a, b, c;
        System.out.print("Enter an integer a for one side: ");
        a = in.nextInt();
        System.out.print("Enter an integer b for one side: ");
        b = in.nextInt();
        System.out.print("Enter an integer c for one side: ");
        c = in.nextInt();
        
        if (a <= 0 || b <= 0 || c <= 0){
            System.out.print("Error: a or b or c cannot be smaller or equal to 0");
        } else if (a > b + c || b > a + c || c > a + b){
            System.out.print("Error: cannot form a triangle from the given lengths");
        } else {
            System.out.print("Can form a tringle");
        }
    }
}