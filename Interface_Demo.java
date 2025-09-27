import java.util.*;
interface Sports
{
	int N_Points = 20;
	int S_Points = 10;
	int D_Points = 5;
}
class Student
{
	int id, sem;
	String name;
	static Scanner sc = new Scanner(System.in);
	void set_Student()
	{
		System.out.println("Enter the Id of the Student : - ");
		id = sc.nextInt();
		System.out.println("Enter the Semester of the Student : - ");
		sem = sc.nextInt();
		SC.nextLine();
		System.out.println("Enter the Name of the Student : - ");
		name = sc.nextLine();
	}
	void get_Student()
	{
		System.out.println("Id  :" + id);
		System.out.println("Semester  :" + sem);
		System.out.println("Name  :" + name);
	}

}
class Test extends Student implements Sports
{
	int pt1,pt2;
	void set_Test()
	{
		System.out.println("Enter the marks of PT1 : - ");
		pt1 = sc.nextInt();
		System.out.println("Enter the marks of PT2 : - ");
		pt2 = sc.nextInt();
	}
	void get_Test()
	{
		System.out.println("Marks for PT1 :" + pt1);
		System.out.println("Marks for PT2 :" + pt2);
	}
	int totalMarks()
	{
		int total;
		System.out.println("1.National Level");
		System.out.println("2.State Level");
		System.out.println("3.District Level");
		System.out.println("Enter your Choice from the menu");
		int choice = sc.nextInt();
		switch(choice)
		{
			case 1:
				{
					total = pt1 + pt2 + N_Points;
					break;
				}
			case 2:
				{
					total = pt1 + pt2 + S_Points;
					break;
				}
			case 3:
				{
					total = pt1 + pt2 + D_Points;
					break;
				}
			default:
				{
					total = pt1 + pt2;
					break;
				}
			}
		return total;
	}
}
class Interface_Demo
{
	public static void main(String[] args) {
		Test t = new Test();
		t.set_Student();
		t.get_Student();
		t.set_Test();
		int total = t.totalMarks();
		t.get_Test();
		System.out.println("Total Marks : - " + total);
	}
}