package Sep24;
import java.util.Scanner;
class FitnessApp{
    public void analyzeStepData(int[] weeklySteps) {
    	int count=0;
       
    for(int i=0;i<weeklySteps.length;i++){
        if(weeklySteps[i]>=10000){            
            count++;
        }
    }
    System.out.println("Goal Days: "+count);

}
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int weeklySteps[]= new int[7];
    for(int i=1;i<weeklySteps.length;i++){
        weeklySteps[i]=sc.nextInt();
    }
    FitnessApp f1= new FitnessApp();
     f1.analyzeStepData(weeklySteps);
    }
}