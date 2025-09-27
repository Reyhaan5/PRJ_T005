class Product
{
	int id,qty;
	String name;
	float price;
	void set_product()
	{
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enter the Product Id: - ");
		id = sc.nextint();
		System.out.println("Enter the name of the product : - ");
		name = sc.nextLine();
		System.out.println("Enter the price of the product : - ");
		price = sc.nextfloat();
		System.out.println("Enter the stock Quantity of the product");
		qty = sc.nextint();
	}
	float calc()
	{
		return price;
	}
	void get_product()
	{
		System.out.println("Name : - "+ name);
		System.out.println("Id : - "+ id);
		System.out.println("Price : - "+ price);
		System.out.println("Quantity : - "+ qty);
	}
}
class product
{
	    public static void main(String[] args) 
	    {
	        Product p[] = new Product[2];
	        int a[];
	        a[] = new int[p.length];
	        for(i=0;i<p.length;i++)
	        {
	        	p[i] = new Product();
	        	p[i].set_product();
	        	
	        }
	        for(i=0;i<p.length;i++)
	        {	        	j=i+1;
	        	if(p[i].price()>p[j].price())
	        		max = p[i].price();
	        	else if (p[i].price()<p[j].price())
	        		max = p[j].price();
	        	else
	        		max = p[i].price();
	        }
	 	    p[max].set_product();

	    }
	        
}