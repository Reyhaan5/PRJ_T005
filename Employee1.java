import java.util.Scanner;
class Employee1
{
	String name;
	int code,bsal;
	Employee1(int c, String n,int sal)
	{
		name= n;
		code = c;
		bsal = sal;
	}
	void getEmp()
	{
		System.out.println("Name:- "+ name );
		System.out.println("Code:- "+ code );
		System.out.println("Basic Salary:- "+ bsal );
	}
	public static void main(String args[]){
		Employee1 emp1 = new Employee1(005, "Reyhaan", 45000000);
		emp1.getEmp();

		/*System.out.println("Name:- "+ emp1.name );
		System.out.println("Code:- "+ emp1.code );
		System.out.println("Basic Salary:- "+ emp1.bsal );*/
	
		

	}

}