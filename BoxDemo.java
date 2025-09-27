class  Box
{
	double width,height,depth;
	Box(double width,double height,double depth)
	{
		this.width = width;
		this.height = height;
		this.depth = depth;
	}
	double volume()
	{
		return width*height*depth;
	}
}
class BoxDemo
{
	public static void main(String args[])
	{
		Box b = new Box(10, 20, 30);
		System.out.println("Volume is : - "+ b.volume());
	}
}