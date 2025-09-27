import java.util.Scanner;
class Employee
{
	
		String name,city,state;
		int code,bs;
		

		void set_emp()
		{
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the Employee name :- " );
			name = sc.next();
			System.out.println("Enter the Employee code :- " );
			code = sc.nextInt();
			System.out.println("Enter the Employee BASIC Salary :- " );
			bs = sc.nextInt();
			System.out.println("Enter City : - ");
			city = sc.next();
			System.out.println("Enter State : - ");
			state = sc.next();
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
			System.out.println("City:- "+city);
			System.out.println("State: - " + state);
			System.out.println("Basic Salry :- "+ bs );
		}
}
class obj_emp
{
	public static void main(String args[])
	{
		float sum = 0.0f;
		int i,n;
		double gsal;
		Scanner cs =new Scanner(System.in);
		System.out.println("How many Employees data do you want to enter :-");
		n = cs.nextInt();
		Employee e[] = new Employee[n];
		System.out.println("Enter the Data for " + n +" employees");
		for(i=0;i<n;i++)
		{
			e[i] = new Employee();
			e[i].set_emp();
		}
		System.out.println("Entered the Data for " + n +" employees");
		for(i=0;i<n;i++)
		{
			e[i].get_emp();
			gsal = e[i].grosssalary();
			sum+=gsal;
			System.out.println("Gross Salary:- Rs"+ gsal );
		}
		System.out.println("Gross Salary of all employees :- Rs"+ sum );
	}
}