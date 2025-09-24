package Sep24;

//Q1. Find the Second Largest Element in an Array
//Write a program to find the second largest element in an integer array.
//If all elements are equal, print “No second largest element”.
//Test Cases:
//Input: {5, 8, 2, 10, 3}
//Output: 8
//Input: {12, 7, 9, 15, 6}
//Output: 12
//Input: {1, 1, 1, 1}
//Output: No second largest element

public class SecondLargestElement {

	public static void main(String[] args) {
		int arr[] ={12, 7, 9, 15, 6};
		int first = arr[0];
		int second = arr[1];
        boolean check=false;
        
        for(int c=0;c<arr.length;c++) {
        	if(arr[c]==first) {
        		check=true;
        	}
        	else {
        		check=false;
        	}
        }
       if(check==true) {
    	   System.out.println("No second largest element");
        }
        else {
        	for (int i = 0; i < arr.length; i++) {
    			if (arr[i] > first) {
    				first = arr[i];
    				for (int j = 0; j < arr.length; j++) {
    					if (arr[j] < first && arr[j] > second) {
    						second = arr[j];
    					}
    				}
    			}
    		}
    		System.out.println("Second Largest Number is: " + second);        }	
	}

}
