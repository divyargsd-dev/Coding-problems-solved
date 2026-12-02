//*replacement all odd digits with even digits and all even digits with odd digits in their original order.
// step1: accept n as a string so that we can iterate from starting digit
// step2: declare two empty arrays even and odd to store even and odd dig respectively and declare 2 int var as indices 
// step3: iterate each char in the string(input no) using for loop 
// step4: convert each char into int to check odd or even
// step5: if that int is odd append that int to odd arr , if even append to even arr
// step6: again iterate the string then convert each char into int if that integer is odd print the even dig in even arr using new index and vice versa
import java.util.Scanner;
public class OddEven_EvenOddDigitReplacement{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int n=s.length();
        int[] odd=new int[n];
        int[] even=new int[n];
        int o=0,e=0;
        for(int i=0;i<n;i++){
            int d=s.charAt(i)-'0';
            if(d%2!=0){
                odd[o++]=d;
            }
            else{
                 even[e++]=d;
            }
        }
        int a=0,b=0;
        for(int i=0;i<n;i++){
            int d=s.charAt(i)-'0';
            if(d%2!=0){
                 System.out.print(even[a++]);
            }
            else{
                System.out.print(odd[b++]);
            }
        }
    }
}
