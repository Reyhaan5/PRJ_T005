class Demo
{
	static int a,b;
	static void add()
	{
		System.out.println("a + b :" + (a+b));
	}
}
class Static_test
{
    public static void main(String[] args) 
    {
    	Demo.a=10;
    	Demo.b=20;
        Demo.add();
    }  
}