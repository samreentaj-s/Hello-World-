import java.util.Scanner;
class CountDigits {

	public static void main(String[] args) {
		int n;
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the num:");
		n=sc.nextInt();
		int count=0;
		for(;n>0; n=n/10) {
			count++;
		}
		
			System.out.println("number of count is=" + count);
		}
	}


