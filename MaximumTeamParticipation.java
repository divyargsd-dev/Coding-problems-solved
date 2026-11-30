
import java.util.*;
public class MaximumTeamParticipation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int eligibilitycount = 0;

        for(int i = 0; i < n; i++) {
            int student_scores = sc.nextInt();
            if(student_scores >= 50) {
                eligibilitycount++;
            }
        }

        System.out.print(eligibilitycount/3);
    }
}