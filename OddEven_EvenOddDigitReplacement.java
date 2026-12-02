//The program must accept an integer N as the input. The program must replace all odd digits with even digits and all even digits with odd digits in their original order.
//Finally, the program must print the modified number as the output.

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
