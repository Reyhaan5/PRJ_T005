class A
{
	int i,j;
	void showij()
	{
		System.out.println("i and j : - "+ i +" "+ j );
	}
}class B extends A
{
	int k;
	void showk()
	{
		System.out.println("k : - "+ k);
	}
	void sum()
	{
		System.out.println("i+j+k :- " + (i + j + k ));
	}
}
class SimpleInheritence
{
	public static void main(String args[])
	{
		B subob = new B();
		subob.i = 7;
		subob.j = 8;
		subob.k = 9;
		System.out.println("Constants of subob  : ");
		subob.showij();
		subob.showk();
		System.out.println("Sum oj i , j and k in subob");
		subob.sum();


	}
}