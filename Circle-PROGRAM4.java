import java.util.Scanner;
class Circle
{
	public static void main(String args[]){
		float radius,area,perimeter;
		System.out.println("Enter the Radius of the Circle  : - ");
		Scanner sc  = new Scanner(System.in);
		radius = sc.nextFloat();
		area = (float)3.14*(float)radius*radius;
		perimeter = 2.0F*3.14F*radius;
		System.out.println("The Area of the Circle is :- " + area);
		System.out.println("The Perimeter of the Circle is :- " + perimeter);

	}
}
