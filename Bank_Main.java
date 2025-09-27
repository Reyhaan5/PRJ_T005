class Bank
{
	int acc_no,balance;
	String name;
	

	Bank(int acc_no, int balance, String name)
	{
		this.acc_no = acc_no;
		this.balance = balance;
		this.name = name;
	}
	void get_Bank()
	{

		System.out.println("Account no : - "+ acc_no );
		System.out.println("Balance : - "+ balance );
		System.out.println("Name  : - "+ name );
	
	}
}
class Bank_Main
{
	public static void main(String args[])
	{
		Bank b1 = new Bank(005, 20000, "HDFC");
		Bank b2 = new Bank(004, 30000, "HSBC");
		b1.get_Bank();
		b2.get_Bank();

	}
}