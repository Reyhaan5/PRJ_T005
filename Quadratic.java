import java.util.Scanner;
import java.lang.Math;
class Quadratic
{
	public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
	int a,b,c;
	System.out.println("Quadratic Equation :  ax^2+bx+c" );
	System.out.println("Enter the X^2 Coefficient of the Quadratic Equation : - ");
	a = sc.nextInt();
	System.out.println("Enter the X Coefficient of the Quadratic Equation : - ");
	b = sc.nextInt();
	System.out.println("Enter the constant  of the Quadratic Equation : - ");
	c = sc.nextInt();
	Float d = (float)(b*b) - 4F*a*c; 
	System.out.println("Delta : - "+ d);

	if(d>=0)
	{
		if(d>0)
		{
			System.out.println("Roots are Real and distinct");
			float rootp,rootn;
			rootp = (-b+(float)Math.sqrt(d))/(float)(2*a);
			rootn = (-b-(float)Math.sqrt(d))/(float)(2*a);
			System.out.println("Root 1 :- " + rootp);
			System.out.println("Root 2 :- " + rootn);
		}
		else
		{
			System.out.println("Roots are Real and same  ");
		}
	}
	else
	{
		System.out.println("Roots are Imaginary");
	}
	}
}
