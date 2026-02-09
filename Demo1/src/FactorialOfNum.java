import java.util.Scanner;
public class FactorialOfNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int n;
		int fact=1;
		System.out.println("enter the number:");
		n=sc.nextInt();
		
		for(int i=1; i<=n; i++) {
			fact=fact*i;
			System.out.println("factorial of number is="+ fact);
		}
	}

}
