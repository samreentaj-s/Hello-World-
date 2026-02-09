import java.util.Scanner;

class LargeSmallest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[] a = new int[5];
		System.out.println("enter 5 elements:");

		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}
		int largest = a[0];
		int smallest = a[0];

		for (int i = 1; i < a.length; i++) {
			if (a[i] > largest) {
				largest = a[i];
			}
			if (a[i] < smallest) {
				smallest = a[i];
			}
		}
		System.out.println("largest=" + largest);
		System.out.println("smallest=" + smallest);
	}

}
