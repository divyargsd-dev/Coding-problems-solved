//Identify and print all integers whose digits are exclusively even. If no such integer exists, print -1.
//1,Read the number of integers (N) and initialize found as false.
//2.Accept each integer and store a copy in a temporary variable.
//3.Extract the last digit using % 10.
//4.Check whether the digit is odd. If odd, set flag to false and stop checking that number.
//5.Remove the last digit using / 10 and repeat until all digits are checked.
//6,If flag remains true, print the original number and set found to true.
//7. If no valid number is found, print -1.


import java.util.*;

public class FilterNumbersContainingOnlyEvenDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean found = false;

        for(int i=0; i<n; i++) {
            int v = sc.nextInt();
            int t = v;
            boolean flag = true;

            while(t>0) {
                int d = t%10;

                if(d%2!=0) {
                    flag = false;
                    break;
                }

                t /= 10;
            }

            if(flag) {
                System.out.print(v+" ");
                found = true;
            }
        }

        if(found==false) {
            System.out.print(-1);
        }
    }
}
