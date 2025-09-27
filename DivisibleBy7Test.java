import java.util.*;
class DivisibleBy7 extends Thread
{
	int start, end;
	String name;
	DivisibleBy7(String name, int s, int e)
	{
		this.name = name;
		start = s;
		end = e;
		start();
	}
	public void run()
	{
		try
		{
			for(int i = start; i<end; i++)
			{
				if(i%7 == 0)
				{
					System.out.println(t.getName()+" -> "+ i);
					sleep(50);
				}
			}
		}
		catch(InterruptedException e)
		{
			System.out.println(name + "Interrupted");// name.to
		}
	}
}
class DivisibleBy7Test
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name of the first Thread");
		String namem = sc.nextLine();
		System.out.println("Enter the name of the second Thread");
		String namemm = sc.nextLine();
		Divisible7 th1 = new Divisible7(namem, 1, 100);
		Divisible7 th2 = new Divisible7(namemm, 101, 200);
	
		try 
		{
			System.out.println("Waiting for the main thread to finish");
			th1.join();
			th2.join();
		}
		catch (InterruptedException e)
		{
			System.out.println("Main Thread Interrupted");
		}
		System.out.println("Is ob1 alive -> " + th1.isAlive());
		System.out.println("Is ob2 alive -> " + th2.isAlive());
	}
}
