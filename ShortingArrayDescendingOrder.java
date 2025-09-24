package Sep24;

//shoring given array in descending order.
//input:{1,2,3,4,5,6,7,8,9}
//out:{9,8,7,6,5,4,3,2,1}
public class ShortingArrayDescendingOrder {

	public static void main(String arg[]) {
		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
		               
		System.out.println("Before Sorting the Array Element:  ");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println("\nAfter Sorting the Array Element: ");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-i-1;j++) {
				if(arr[j]<arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		
	}

}
