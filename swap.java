class Test
{
	int a,b;
	void callbyvalue(int a, int b)
	{
		int temp = a;
		a = b;
		b = temp;
	}
	Test (int i, int j)
	{
		 this.a = i;
		 this.b = j;
	}
	void callbyrefernce(Test ob)
	{
		int temp = a;
		a = b;
		b = temp;
	}
	Test(){}//Default Constructor is Mandatory error: constructor Test in class Test cannot be applied to given types;
}
class swap
{
	public static void main(String args[])
	{
		int a = 75;
		int b = 25;
		Test t1 = new Test(a,b);
		System.out.println("Call By Value : - ");
		System.out.println("Before Swapping value of a & b are : - "+ a +"  "+ b);
		t1.callbyvalue(a,b);
		System.out.println("After Swapping value of a & b are : - "+ a +"  "+ b);

		Test t2 = new Test(a,b);
		System.out.println("Call By Referenece : - ");
		System.out.println("Before Swapping value of a & b are : - "+ t2.a +"  "+ t2.b);
		t2.callbyrefernce(t2);
		System.out.println("After Swapping value of a & b are : - "+ t2.a +"  "+ t2.b);
	} 
}