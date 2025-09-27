import java.util.*;
class commandlineadd
{
	public static void main(String args[])
	{
		int a,b;
		/*for(int i =0;i<args.length;i++)
		{*/
			a = Integer.parseInt(args[0]);
			b = Integer.parseInt(args[1]); 
		//}
		
		int c = a + b;
		System.out.println("Addittion is : - " + c);
	}
}