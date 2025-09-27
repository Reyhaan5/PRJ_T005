import java.util.Scanner;
class person
{
	int name ,age;
	void getperson()
	{
		System.out.println("Name : - " + name);
		System.out.println("age : - " + age);
	}
}
class Employee extends person
{
		
		int code,bs;
		void getemployee()
		{
			System.out.println("Code:- "+ code );
			System.out.println("Basic Salary:- "+ bs );
		}
	}


class employeeinheritence
{
	public static void main(String args[])
	{
		employee emp = new employee();
		emp.name= "Reyhaan";
		emp.age= 15;
		emp.code= "005";
		emp.bs= 2520;
	}
}