
import java.util.*;
public class MaximumTeamParticipation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); //get input for no of students
        int eligibilitycount = 0;//initialize count of students eligible for team participation as zero 

        for(int i = 0; i < n; i++) {
            int student_scores = sc.nextInt();//get input for student scores
            if(student_scores >= 50) { //check if student scores are greater than or equal to 50
                eligibilitycount++; //increment the count of students eligible for team participation
            }
        }
        //each team consists of 3 students, so divide the count of eligible students by 3 to get the maximum number of teams that can be formed
        System.out.print(eligibilitycount/3);
    }
}