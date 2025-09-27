import java.util.Scanner;
class Employee
{
	
		String name;
		int code,bs;
		

		void set_emp()
		{
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the Employee name :- " );
			name = sc.nextLine();
			System.out.println("Enter the Employee code :- " );
			code = sc.nextInt();
			System.out.println("Enter the Employee BASIC Salary :- " );
			bs = sc.nextInt();
		}
		
		double grosssalary()
		{

			 double ta = 0.15*bs;
			double da = 0.69*bs;
			double  hra = 0.47*bs;
			return (ta + da + hra + bs) ;
		}
		
		void get_emp()
		{
			System.out.println("Name:- "+ name );
			System.out.println("Code:- "+ code );
			System.out.println("Basic Salry :- "+ bs );

			
		}
}
class Employee_test
{
	public static void main(String args[])
	{
		Employee e1 = new Employee();
		double gsal;
		
		e1.set_emp();
		e1.get_emp();
		gsal = e1.grosssalary();
		System.out.println("Gross Salary:- Rs"+ gsal );
	}
}