package Sep24;

//RideSharingApp
//Scenario:
//You're developing a ride-sharing app like Uber. When a user requests a ride, the
//system must find the closest available driver based on estimated time of arrival (ETA).
//ETAs are stored in an array.
//
//Problem Statement:
//Write a Java method that takes an array of integers representing ETA (in minutes)
//for all available drivers and returns the index of the driver with the shortest ETA.
//
//public int findClosestDriver(int[] etas) {
//    // implement logic here
//}
//
//
//Example Input:
//[7, 3, 5, 2, 6]
//Output:
//3 (driver at index 3 has ETA = 2 min)
//Sample Input
//[7, 3, 5, 2, 6]
//Sample Output
//3 (driver at index 3 has ETA = 2 min)

import java.util.Scanner;
class RideSharingApp{
    public int findClosetDriver(int[] num){
        int min= num[0];
        int index=-1;
     for(int i=0;i<num.length;i++){
        if(num[i]<min){
            min=num[i];
            index=i;
        }
    }
	return index+min;
    }
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int num[]= new int[5];
    for(int i=0;i<num.length;i++){
         num[i]=sc.nextInt();
    }
    RideSharingApp r1= new RideSharingApp();
    int result=r1.findClosetDriver( num);
    System.out.println(result);

    }
}