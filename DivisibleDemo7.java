import java.util.*;
class Divisible7 implements Runnable
{
	String name;
	Thread t;
	int start, end;
	Divisible7(String name, int s, int e)
	{
		this.name = name;
		t = new Thread(this, name);
		start = s;
		end = e;
		t.start();//Starts the Thread
	}
	public void run()
	{
		try
		{
			for(int i=start; i<end; i++)
			{
				if(i%7 == 0)
				{
					System.out.println(t.getName()+" -> "+ i);
					Thread.sleep(50);
				}

			}
		}
		catch(InterruptedException e)
		{
			System.out.println( name + "Interrupted");
		}

		System.out.println("Exiting");
    }
}

class DivisibleDemo7
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name of the first Thread");
		String namem = sc.nextLine();
		System.out.println("Enter the name of the second Thread");
		String namemm = sc.nextLine();
		Divisible7 ob1 = new Divisible7(namem, 1, 100);
		
		Divisible7 ob2 = new Divisible7(namemm, 101, 200);
	
	try 
	{
		System.out.println("Waiting for the main thread to finish");
		ob1.t.join();
		ob2.t.join();
	}
	catch (InterruptedException e)
	{
		System.out.println("Main Thread Interrupted");
	}
	System.out.println("Is ob1 alive -> " + ob1.t.isAlive());
	System.out.println("Is ob2 alive -> " + ob2.t.isAlive());
	}
}
