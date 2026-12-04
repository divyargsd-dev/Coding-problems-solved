//Determine the frequency of each vowel in a given string and display their individual counts
//1.accept string
//2.initialize five vowel counters to zero
//3.traverse each char using for loop
//4.identify the vowel and increment to its corresponding counter
//5.print count of each vowel along with the vowel
import java.util.*;
public class CountofeachVowelsinaString{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int a=0,e=0,i=0,o=0,u=0;
        for(int x=0;x<s.length();x++){
            char c=s.charAt(x);
            if(c=='a'){
                  a++;
            }
            else if(c=='e'){
                e++;
            }
            else if(c=='i'){
                i++;
            }
            else if(c=='o'){
                o++;
            }
            else if(c=='u'){
                u++;
            }
        }
        System.out.print("a-"+a+" e-"+e+" i-"+i+" o-"+o+" u-"+u);

    }
}