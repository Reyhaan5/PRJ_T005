import java.util.*;
class Employee
{
	int Id;
	String First_Name = new String();
	String Last_Name = new String();
	double Sal;
	static Scanner sc = new Scanner(System.in);
	Employee()
	{
		Id = 0;
		First_Name = "";
		Last_Name = "";
	}
	void setId()
	{
		System.out.println("Enter the Employee Id : - ");
		Id = sc.nextInt();

	}
	void setFirst_Name()
	{
		System.out.println("Enter the Employee First_Name : - ");
		First_Name = sc.nextLine();
		sc.nextLine();//buffer
	}
	void setLast_Name()
	{
		System.out.println("Enter the Employee Last_Name : - ");
		Last_Name = sc.nextLine();
	}
	void setSal()
	{
		System.out.println("Enter the Employee Monthly Salary : - ");
		Sal = sc.nextDouble();
	}
	void getId()
	{
		System.out.println("Employee Id : - " + Id);
	}
	void getFirst_Name()
	{
		System.out.println("First_Name : - " + First_Name);
	}
	void getLast_Name()
	{
		System.out.println("Last_Name : - " + Last_Name);		
	}
	void getSal()
	{
		System.out.println("Monthly Salary : - " + Sal);		
	} 
}
class EmployeeTest
{
	public static void main(String[] args) {
		Employee e1 = new Employee(); 
		e1.setId();
		e1.setFirst_Name();
		e1.setLast_Name();
		e1.setSal();
		e1.getId();
		e1.getFirst_Name();
		e1.getLast_Name();
		e1.getSal();
		Employee e2 = new Employee();
		e2.setId();
		e2.setFirst_Name();
		e2.setLast_Name();
		e2.setSal();
		e2.getId();
		e2.getFirst_Name();
		e2.getLast_Name();
		e2.getSal();
	}
	
}