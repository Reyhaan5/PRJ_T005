class CurrentThreadDemo
{
	public static void main(String[] args) {
		Thread t = Thread.currentThread();
		System.out.println("Current Thread :  -" + t);
		System.out.println("Before Name Change : -" + t.getName());
		t.setName("MyThread");
		System.out.println("After Name Change : -" + t.getName());
		try{
			for(int i =5;i>0;i--)
			{
				System.out.println(i);
				Thread.sleep(1000);
			}
		}catch(InterruptedException e)
		{
			System.out.println("MainThread Interrupted");
		}
	}
}