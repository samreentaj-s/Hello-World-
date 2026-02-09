import java.util.Scanner;
class Swap {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int a=2;
		int b=7;
		
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("a="+a);
		System.out.println("b="+b);


	}

}
