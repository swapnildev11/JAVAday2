package Sep24;
//input:{1,1,1,1,1};
public class ComparetheArray {

	public static void main(String[] args) {
		int arr[]={1,1,1,1,1};
		int equal=arr[0];
		boolean check=false;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==equal) {
				check=true;
			}
			else {
				check=false;
			}
		}
		if(check) {
			System.out.println("All element are same✅");
		}
		else {
			System.out.println("All element are different❌");
		}

	}

}
