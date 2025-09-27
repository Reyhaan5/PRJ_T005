class Ex2
{
	public static void main(String[] args) {
		int a,d;
		try{
			d= 0;
			a =42/d;
			System.out.println("This will not be  Printed");
		}
		catch(ArithmeticException e)
		{
			System.out.println("Division by Zero" + e);
		}
		System.out.println("After try/catch ");
	}
}