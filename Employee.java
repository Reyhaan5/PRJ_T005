import java.util.Scanner;
class Employee
{
	public static void main(String args[]){
		String name;
		int code,bs;
		float gs,ta,hra,da;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Employee name :- " );
		name = sc.nextLine();
		System.out.println("Enter the Employee code :- " );
		code = sc.nextInt();
		System.out.println("Enter the Employee BASIC Salary :- " );
		bs = sc.nextInt();
		ta = 0.12F*bs;
		da = 0.68F*bs;
		hra = 0.37F*bs;
		gs = ta + da + hra + bs ;
		System.out.println("Name:- "+ name );
		System.out.println("Code:- "+ code );
		System.out.println("HRA:- "+ hra );
		System.out.println("DA:- "+ da );
		System.out.println("TA:- "+ ta );
		System.out.println("Basic Salary:- "+ bs );
		System.out.println("Gross Salary:- "+ gs );
		

	}

}