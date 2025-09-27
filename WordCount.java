import java.util.*;

class WordCount
{
	public static void main(String[] args) {
		int wc1=1, wc2=1;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		String des1 = sc.nextLine();
		String des2 = des1;
		System.out.println("charAt ->");
		for(int i =0;i <des1.length(); i++)
		{
			if(des1.charAt(i) == ' ')
				wc1++;
		}
		System.out.println("toCharArray ->");
		char desc[] = des2.toCharArray();
		for(int i =0;i <desc.length; i++)
		{
			if(desc[i] == ' ')
				wc2++;
		}

		
	}
}
