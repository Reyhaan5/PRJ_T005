import java.util.Scanner;
class Addscanner

{
	public static void main (String args[]){
		Scanner sc = new Scanner(System.in);
		int a,b,c;
		System.out.println("Enter the First Number:- ");
		a = sc.nextInt();
		System.out.println("Enter the Second Number:- ");
		b = sc.nextInt();
		c = a + b;
		System.out.println("The Addition of  "+ a + " and " + b + " is :- "+ c);
		
		
	}
}