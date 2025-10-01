import java.util.Scanner;

public class Fermat{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int a,b,c,n;
        System.out.print("Enter an integer for a: ");
        a = in.nextInt();
        System.out.print("Enter an integer for b: ");
        b = in.nextInt();
        System.out.print("Enter an integer for c: ");
        c = in.nextInt();
        System.out.print("Enter an integer for n: ");
        n = in.nextInt();
        
        if (n > 2 && (Math.pow(a, n) + Math.pow(b, n) == Math.pow(c, n))){
            System.out.println("Holy smokes, Fermat was wrong!");
        } else {
            System.out.print("No, that doesn't work.");
        }
    }
}
