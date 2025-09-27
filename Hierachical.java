import java.util.*;
class Person
{
	private String name;
	private int age;
	
	Person(String name, int age)
	{
		this.name = name;
		this.age = age;
	}
    void getPerson()
	{
		System.out.println("Name : - " + name);
		System.out.println("age : - " + age);
	}
}
class Faculty extends Person
{
		
		private int id,bs;
		private float  exp;
		Faculty(String name, int age,int id, float exp, int bsal)
		{
			super(name, age);
			this.id  = id;
			this.exp = exp;
			bs = bsal;
		}
		double grosssalary()
		{
			getPerson();
			double ta = 0.15*bs;
			double da = 0.69*bs;
			double  hra = 0.47*bs;
			return (ta + da + hra + bs) ;
		}
		void getFaculty()
		{
			getPerson();
			System.out.println("Id:- "+ id );
			System.out.println("Experience:- "+ exp );
			System.out.println("Basic Salary:- "+ bs );
		}
	}

class Student
{
	private int roll_no,m1,m2;
	Student(int roll_no,int m1,int m2)
	{
		this.rollno = roll_no;
		this.m1 = m1;
		this.m2 = m2;
	}
	float avgMarks()
	{
		return ((m1f+m2f)/2.0f);
	}
	void getStudent()
	{
		System.out.println("Roll no : - "+ roll_no);
		System.out.println("Marks of Subject 1 : - "+ m1);
		System.out.println("Marks of Subject 2  : - "+ m2);
	}
}
class Hierachical
{
	public static void main(String args[])
	{
		//Person p = new Person("Reyhaan",17);
		//p.getPerson();
		Faculty f = new Faculty ("Reyhaan",17,005,1.2f,25000);
		double gsal = f.grosssalary();
		f.getFaculty();
		System.out.println("Gross salary :  - "+gsal);
		Student s = new Student(005,70,50);
		float avg = getavgMarks;
		s.getStudent();
		System.out.println("Average : - "+ m2);
		
	}
}