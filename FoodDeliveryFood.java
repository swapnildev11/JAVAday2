package Sep24;

import java.util.Scanner;

class FoodDeliveryApp {
	public int[] updateOrderQueue(int[] currentOrders, int newOrderId) {
		for (int i = 1; i < currentOrders.length; i++) {
			currentOrders[i - 1] = currentOrders[i];
		}
		currentOrders[currentOrders.length - 1] = newOrderId;
		return currentOrders;
	}

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int currentOrders[] = new int[4];
		for (int i = 0; i < currentOrders.length; i++) {
			currentOrders[i] = sc.nextInt();
		}
		int newOrderId = sc.nextInt();
		FoodDeliveryApp f1 = new FoodDeliveryApp();
		int result[] = f1.updateOrderQueue(currentOrders, newOrderId);
		for (int i = 0; i < result.length; i++) {
			System.out.print(result[i] + " ");
		}
	}
}
