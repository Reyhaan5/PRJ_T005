import java.util.*;

class Bmi
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no of persons you want to calculate : -");
		int n = sc.nextInt(); 
		int i;
		for(i=n;i>=0;i--)
		{
		System.out.println("Enter Height : -");
		float h = sc.nextFloat();
		System.out.println("Enter Weight : -");
		float w = sc.nextFloat();
		float bmi;
		bmi = w/(h*h);

		if(bmi>=18.5)
		{
			if(bmi<=24.9 )
			{
				System.out.println("Normal Weight Bmi = "+ bmi);
			}
			else
			{
				if(bmi<=29.0)
				{
					System.out.println("Overweight Bmi = "+ bmi);
				}
				else
				{
					System.out.println("Obese Bmi = "+ bmi);
				}
			}
		}
		else
		{
			System.out.println("Underweight Bmi = "+ bmi);
		}
		}
		
	}
}