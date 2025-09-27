// Dynamic method Dispatch example program
// DMD = Inheritence + Method Overriding + Super class Refernce variable refering to subclass object
interface Figure
{
	double area();
}
class Rectangle implements Figure
{
	double dim1;
	double dim2;

	Rectangle(double a, double b)
	{
		this.dim1 = a;
		this.dim2 = b;
	}

	public double area()
	{
		System.out.println("Ther Area of Rectangle is : - ");
		return dim1*dim2;
	}
}
class Triangle implements Figure
{
	double dim1;
	double dim2;

	Triangle(double a, double b)
	{
		this.dim1 = a;
		this.dim2 = b;
	}
	public double area()
	{
		System.out.println("Ther Area of Triangle is : - " );
		return (dim1 * dim2)/2.0;
	}
}
class FigureTest
{
    public static void main(String[] args) 
    {
    	Figure f;
		Rectangle r = new Rectangle(9, 5);
		Triangle t = new Triangle(10, 8);
		f=r;// f = superclass reference (interface), r= sub class object 
		System.out.println(r.area());
		f=t;
		System.out.println(t.area()); 
	}
}