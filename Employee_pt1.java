import java.util.*;

class Employee
{
	String name;
	int code;
	static Scanner sc = new Scanner(System.in);
	void set_Employee()
	{
		System.out.println("Enter the name and code of the Employee");
		name = sc.next();
		code = sc.nextInt();
	}
	void get_Employee()
	{
		System.out.println("Name : "+name);
		System.out.println("Code : "+code);
	}
}
class DailyWages extends Employee
{
	float rph;
	float nhw;
	double wage;
	void set_Wages()
	{
		System.out.println("Enter the Rate per hour and no of hours worked");
		rph = sc.nextFloat();
		nhw = sc.nextFloat();
	}
	void get_Wages()
	{
		get_Employee();
		System.out.println("Rate per Hour" +rph);
		System.out.println("No of Hours Worked"+nhw);
		System.out.println("Wage : - "+ wage);
	}
	void calWages()
	{
		if(nhw>40.0)
			rph*=1.5;
		wage = (double)rph * nhw;

	}
}
class Permenant 
{
	int id,bsal;
	double netSal,gsal;
	static Scanner sc= new Scanner(System.in);
	void set_Permenant()
	{
		System.out.println("Enter id and bsal");
		id = sc.nextInt();
		bsal = sc.nextInt();
	}
	void get_Permenant()
	{
		System.out.println("Id : "+ id);
		System.out.println("Basic Salary :"+bsal);
		System.out.println("Gross Salary :"+gsal);
		System.out.println("Net Sal : "+netSal);
	}
	void calGrossSal()
	{
		gsal = (double)bsal + (double)(0.77*bsal)+(0.46*bsal);
		netSal = gsal - (0.05*gsal);
	}
}
class Employee_pt1
{
    public static void main(String[] args) 
    {
        DailyWages d = new DailyWages();
        Permenant p = new Permenant();
        d.set_Employee();
        d.set_Wages();
        d.calWages();
        p.set_Permenant();
        p.calGrossSal();
        d.get_Wages();
        p.get_Permenant();
    }
        
	        
}