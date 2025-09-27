class Multicatch
{
	public static void main(String[] args) {
		try{
			int a =args.length;
			System.out.println("a = "+ a);
			int b = 42 / a;
			int c[] ={1};
			c[42] = 1;
			System.out.println("This will not be printed");
		}
		catch(ArithmeticException e)
		{
			System.out.println("Division by Zero" + e);
		}

		//catch(ArrayIndexOutOfBoundsException e)
		//{
		//	System.out.println("Array index oob" + e);
		//}
		catch(Exception e)
		{
			System.out.println("For Handling all Exceptions");
		}
		System.out.println("After try/catch block ");
	}
}