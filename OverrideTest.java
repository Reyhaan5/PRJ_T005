//Method Overriding example program

class AddSub 
{
	int num1, num2;
	AddSub(int a, int b)
	{
		num1 = a;
		num2 = b;
	}
	void calculate() // superclass method
	{
		System.out.println("Addition :- " + (num1+num2));
		System.out.println("Subtraction :- " + (num1-num2));
	}
}
class MulDiv extends AddSub 
{
	MulDiv(int a, int b)
	{
		super(a,b);
	}
	void calculate()// subclass method
	{
		System.out.println("Multiplication :- " + (num1*num2));
		System.out.println("Division :- " + (num1/num2));
	}
}
class OverrideTest 
{
    public static void main(String[] args) 
    {
      MulDiv m = new MulDiv(20, 10);
      m.calculate();  
    }     
}