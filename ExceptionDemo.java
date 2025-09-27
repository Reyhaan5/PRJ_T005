import java.util.*;
class MyException extends Exception
{

}
class ExceptionDemo{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("two numbers :- ");
		int n1 = 10;
		int n2 = 0;
		System.out.println("numbers :- " + n1);
		System.out.println("numbers :- " + n2);
		try{
			int d = n1/n2;
		}catch(ArithmeticException e)
		{
			System.out.println("Denominator cannot be Zero" + e);
		}

	}
}