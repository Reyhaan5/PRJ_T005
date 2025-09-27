import java.util.*;
class Box{
	double height;
	double depth;
/*Box()
{
	 height = 0;
	 depth = 0;
}*/

Box(double h,double d)
{
	 height = h;
	 depth =d;
}
void getBox()
{
	System.out.println("height and depth : - "+ height +"and"+ depth);
}

}
class BoxWeight extends Box
{
	double  weight;
	void getBoxWeight()
{
	System.out.println("weight : - "+ weight);
}
double volume ()
{
	return weight*height*depth;
}
}
class BoxInheritence
{
	public static void main(String args [])
	{
		BoxWeight mybox1 = new BoxWeight(10, 20);
		mybox1.weight = 10;
		mybox1.height = 20;
		mybox1.depth = 30;
		mybox1.getBoxWeight();
		mybox1.getBox();
		double vol = mybox1.volume();
		System.out.println("Volume is : - " + vol);
	}
}
