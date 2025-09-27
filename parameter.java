import java.util.*;
class Box{
	double width;
	double height;
	double depth;

Box()
{
	 width = 0;
	 height = 0;
	 depth = 0;
}

Box(double w, double h,double d)
{
	 width = w;
	 height = h;
	 depth =d;
}
double volume ()
{
	return width*height*depth;
}
}
class parameter
{
	public static void main(String args [])
	{
		Box mybox1 = new Box(10,20,30);
		double vol = mybox1.volume();
		System.out.println("Volume is : - " + vol);
	}
}
