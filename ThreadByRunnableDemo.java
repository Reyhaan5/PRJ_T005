import java.util.*;
class ThreadByRunnable implements Runnable
{
	Thread t;

	ThreadByRunnable(String str)
	{
		t = new Thread(this, str);
		System.out.println("Current Thread in action" + Thread.currentThread());
		System.out.println("Before Name Change : - " + t.getName());
		t.start();
	}
	public void run()
	{
		try{
			for(int i=1;i<=10;i++)
				{
				System.out.println("5 * " + i +" = " + 5*i);
				Thread.sleep(500);
				}
		}catch(InterruptedException e){
			System.out.println(t.getName()+"Interrupted.");
		}
		t.setName("Table5_Child");
		System.out.println("After Name change " + t.getName());
		System.out.println("Exiting..." + t.currentThread());
	}
}
class ThreadByRunnableDemo{
	public static void main(String[] args) {
		new ThreadByRunnable("Child");
		Thread tm = Thread.currentThread();
		System.out.println("Thread in action : - " + tm);
		System.out.println("Before the name change : - " + tm.getName());
		try{
			for(int i=1;i<=10;i++){
			System.out.println("10 * " + i +" = " + 10*i);
			Thread.sleep(1000);
			}
		}catch(InterruptedException e){
			System.out.println("Main Thread Interrupted");
		}
		tm.setName("Table10_Child");
		System.out.println("After the name change : - " + tm.getName());
		System.out.println("Exiting the main Thread." + tm.currentThread());
	}
}