// Extract the tens digit from each integer calculate separate sums for odd and even digits
//and print the max sum
// 1.Read integers until input ends using while loop(count of integers is not known)
//2. Extract the tens digit t from each integer
//3. Calculate separate sums for odd and even tens digits
//4. Print the sum which is maximum among two

import java.util.Scanner;
public class MaximumSumOfOddAndEvenTensDigits {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int oddsum = 0;
        int evensum=0;
        while(sc.hasNextInt()){
            int num=sc.nextInt();
            int tensdigit =(Math.abs(num)/10)% 10;
            if(tensdigit%2==0){
                evensum+=tensdigit;
            } else {
                oddsum+=tensdigit;
            }
        }
        System.out.println(Math.max(oddsum,evensum));
    }
}