package Sep24;

// arrange the given array in Ascending order
//{5,8,3,4,2};/
public class ShortingArrayAscendingOrder {

	public static void main(String[] args) {
		int arr[] = { 1, 8, 1, 4,4,7,1,6};
		System.out.println("Before Sorting, element are: ");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println("\n");
		System.out.println("After Sorting, element are: ");
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length - i - 1; j++) {
				if (arr[j] <
						arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp; 
				}
			}
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}

	}

}
