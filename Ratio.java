import java.util.Scanner;
class Male_to_female_ratio
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);

		int male,female;
		float ratio;
		System.out.println("Enter the Number of Males : - ");
		male  = sc.nextInt();
		System.out.println("Enter the Number of Females : - ");
		female  = sc.nextInt();
		ratio = (float)male/female;
		System.out.println("Ratio: - " + ratio);
		
	}
}