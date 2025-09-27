import java.util.Scanner;
class Book
{
	String title, author;
	int qty;
	double price;
	static Scanner sc = new Scanner(System.in);
	void set_Book()
	{
		System.out.println("Enter the name, author, quantity and price pof the book");
		title = sc.next();
		author = sc.next();
		qty = sc.nextInt();
		price = sc.nextDouble();
	}
	double valuation()
	{
		return ((double)qty*(double)price);
	}
	void get_Book()
	{
		System.out.println("Title : - " + title);
		System.out.println("Author : - " + author);
		System.out.println("Quantity : - " + qty);
		System.out.println("Price : - " + price);
    }
}
class Book_Main
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no of Books details do you want to enter : ");
		int n = sc.nextInt();
		Book b[] = new Book[n];
		int i;
		for(i=0;i<n;i++)
		{
			b[i] = new Book();
			b[i].set_Book();

		} 
		for(i=0;i<n;i++)
		{
			double val = b[i].valuation();
			if((b[i].title).equals("Java Programming")  )
			{
				b[i].get_Book();
				System.out.println("Valuation : - " + val);
			}
			
			
		} 
	}
}

	
