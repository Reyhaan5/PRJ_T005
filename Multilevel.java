import java.util.*;
class Box{
	double width;
	double height;
	double depth;

	Box(double w,double h,double d)
	{
		 width = w;
		 height = h;
		 depth = d;
	}
	void getBox()
	{
		System.out.println("width,height and depth : - "+ width +","+ height +" and  "+ depth);
	}
	double volume ()
	{
		return width*height*depth;
	}

}
class BoxWeight extends Box
{
	double weight;
	
	BoxWeight(double w,double h,double d,double weight)
	{
		super(w,h,d);
		this.weight = weight;
	}
	void getBoxWeight()
	{
		System.out.println("weight : - "+ weight);
	}
	
}
class Shipment extends BoxWeight
{
	float cost;
	Shipment(double w,double h,double d,double weight,float cost)
	{
		super(w,h,d,weight);
		this.cost = cost;
	}
	void getShipment()
	{
		System.out.println("Cost : - "+ cost);
	}
}
class Multilevel
{
	public static void main(String args [])
	{
		Shipment s = new Shipment(10,20,30,40,50);
		s.getBox();
		double vol = s.volume();
		System.out.println("Volume is : - " + vol);
		s.getBoxWeight();
		s.getShipment();
		
		
	}
}
