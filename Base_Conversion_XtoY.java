//Convert a given number N from base X to base Y and print the converted value.
// Algo
// 1. Accept N, X and Y as input.
// 2.Convert N from base X to its decimal representation.
// 3. Convert the decimal value into base Y.
// 4. Print the final converted value.
import java.util.Scanner;

public class Base_Conversion_XtoY {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String n= sc.next();
        int x= sc.nextInt();
        int y=sc.nextInt();
        long dec=0;

         for (int i=0; i<n.length();i++) {
            int d=n.charAt(i)-'0';
            dec=dec * x + d;
        }
        StringBuilder res=new StringBuilder();
        while (dec > 0) {
            res.append(dec % y);
            dec /=y;
        }
       System.out.print(res.reverse());
    }
}
