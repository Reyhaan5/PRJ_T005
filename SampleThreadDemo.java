import java.util.*;
class SampleThread extends Thread{
	SampleThread(String name){
		super(name);
		
		System.out.println("Thread in action : - " + currentThread());
		System.out.println("Before the name change : - " + this.getName());
		start();
	    }
		public void run()
		{
			try{
				for(int i=1;i<=10;i++)
				{
				System.out.println("5 * " + i +" = " + 5*i);
				Thread.sleep(500);
				}
			}
			catch(InterruptedException e){
				System.out.println(getName()+ " Interrupted");
			}
			this.setName("...5table Thread(child)...");
			System.out.println("After the name change : - " + this.getName());
			System.out.println("Exiting the child Thread." + currentThread());
		}
	}
class SampleThreadDemo
{
	public static void main(String[] args) {
		new SampleThread("Child Thread");
		Thread t = Thread.currentThread();
		System.out.println("Thread in action : - " + Thread.currentThread());
		System.out.println("Before the name change : - " + t.getName());
		try{
			for(int i=1;i<=10;i++){
			System.out.println("10 * " + i +" = " + 10*i);
			Thread.sleep(1000);
			}
		}catch(InterruptedException e){
			System.out.println("Main Thread Interrupted");
		}
		t.setName("...10table Thread(child)...");
		System.out.println("After the name change : - " + t.getName());
		System.out.println("Exiting the main Thread." + t.currentThread());
	}
}