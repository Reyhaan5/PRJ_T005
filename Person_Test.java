import java.util.*;
class Person
{
	int id;
	String name;
	String city = new String();
    static  Scanner sc = new Scanner(System.in); 
          
	Person(int id, String name, String city)
	{
		this.id = id;
		this.name = name;
		this.city = city;
	}
	void getPerson()
	{
		System.out.println("Id : - " + id);
		System.out.println("Name : - " + name);
		System.out.println("City :  -" + city);
	}
}
class Student extends Person
{
	String branch;
	int semester;
	float marks[] = new float[5];

	Student(int id, String name, String city, String branch, int semester, float[] marks)
	{
		super(id, name, city);
		this.branch = branch;
		this.semester = semester;
		this.marks = marks;
			
	}
	float avgMarks()
	{
		float sum = 0.0F, avg = 0.0F;
		for(int i = 0; i < 5; i++)
		{
			sum += marks[i];
		}
		int n = marks.length;
		avg = sum/ (float)n;
		return avg;
	}
	void getStudent()
	{
		System.out.println("Branch : - " + branch);
		System.out.println("Semester : - " + semester);
		System.out.println("Marks for ");
		for(int i = 0; i < marks.length; i++)
			System.out.println("Subject "+ (i+1) +" is : - " + marks[i]);
	}

}
class VisitingTeacher extends Person
{
	float experience;
	float rate;
	VisitingTeacher(int id, String name, String city, float experience, float rate)
	{
		super(id, name, city);
		this.experience = experience;
		this.rate = rate; 
	}
	float calSalary()
	{
		System.out.println("Enter the nubers of hours worked per month");
		float noh = sc.nextFloat(); 
		if(noh > 40.0F)
			rate = 1.5f*rate;
		return(noh * rate);
	}
	void getVisitingTeacher()
	{
		System.out.println("Experience(in years) : -" + experience);
		System.out.println("Rate (Lecture per hour) : - " + rate);
	}
}
class Person_Test
{
    public static void main(String[] args) 
    {
    	float m[] = {22.0F,24.0F,24.0F,27.0F,27.0F};
        Student s = new Student(5, "Reyhaan Ansari", "Mumbai", "IT", 3, m);
        s.getPerson();
        s.getStudent();
        System.out.println("Average Marks : - " + s.avgMarks());
        VisitingTeacher v = new VisitingTeacher(65, "Feroz Sir", "Mumbai", 9.4F, 47);
        v.getPerson();
        v.getVisitingTeacher();
        System.out.println("Salary: - " + v.calSalary());
    }   
        
}