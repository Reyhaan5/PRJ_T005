import java.util.*;
class Account
{
	private int accountNo;
	private String name;
	double balance;
	private String branch;
	static Scanner sc = new Scanner(System.in);
	void setAccount()
	{
		System.out.println("Enter the Account no : - ");
		accountNo = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the name of the Account holder : - ");
		name = sc.nextLine();
		System.out.println("Enter the Balance : - ");
		balance = sc.nextDouble();
		sc.nextLine();
		System.out.println("Enter the Branch : - ");
		branch = sc.nextLine();
	}
	void getAccount()
	{
		System.out.println("Account no : - " + accountNo);
		System.out.println("Name of the Account Holder : - " + name);
		System.out.println("Balance : - " + balance);
		System.out.println("Branch name : - " + branch);
	}

}
class Savings extends Account
{
	float intrestRate;
	final int withdrawalLimit = 3;
	final double minBalance = 3000;
	boolean isSalaryAccount;
	int withdrawCount = 0;

	void setSavings()
	{
		System.out.println("Enter the Interest rate : - ");
		intrestRate = sc.nextInt();
		System.out.println("Is this Account Salary-Linked : - ");
		isSalaryAccount = sc.nextBoolean();
	}
	void calculateIntrest()
	{
		double intrest = intrestRate * balance / 100.0;
		System.out.println("Intrest Amount : - " + intrest);
	}
	void withdraw(double amt)
	{
		if(!isSalaryAccount && balance-amt < minBalance)
		{
			System.out.println("Withdrawal denied! Minimum balance must be maintained.");
        } 
		else if(withdrawCount >= withdrawalLimit )
		{
			System.out.println("Withdrawal denied! Withdrawal limit Exceded.");
		}
		else
		{
			balance-=amt;
			System.out.println("Updated balance after Withdrawal " + balance);
			withdrawCount= withdrawCount + 1;
		}
	}
	void getSavings()
	{
		System.out.println("Interest rate : - " + intrestRate);
		System.out.println("Account Salary-Linked : - " + isSalaryAccount);
	}
}

class Current extends Account
{
	final double overdraftLimit = 20000;
	double serviceCharge;
	String companyName;

	void setCurrent()
	{
		System.out.println("Enter the Service Charge : - ");
		serviceCharge = sc.nextDouble();
		sc.nextLine();//buffer Input
		System.out.println("Enter the Company name : - ");
		companyName = sc.nextLine();
	}

	void withdraw(double amt)
	{
		if (amt <= balance + overdraftLimit) {
			balance -= amt;
            System.out.println("Withdrawal successful New Balance: " + balance);
        } else {
            System.out.println("Withdrawal denied! Exceeds overdraft limit.");
        }
    }
    void deductServiceCharge()
    {
    	//dedeucted after each withdrawal
    	balance -= serviceCharge;
        System.out.println("Service Charge of ₹" + serviceCharge + " deducted. Balance: " + balance);
    }
    void getCurrent()
    {
    	System.out.println("Company Name : - " + companyName);
    	System.out.println("Service Charge : - " + serviceCharge);
    }
	}

class Account_test
{
    public static void main(String[] args) 
    {
        
        int choice;
        System.out.println("1.Savings Account");
        System.out.println("2.Current Account");
        System.out.println("Enter the type of Accountt : -");
        choice = Account.sc.nextInt();
        switch(choice)
        {
        	case 1:{
        		int ch;
        		Savings s = new Savings();
        		s.setAccount();
        		s.setSavings();
        		do{
        		System.out.println("Enter which operation do you want to perform : -");
        		System.out.println("1.Check Intrest");
        		System.out.println("2.Withdraw Amount");
        		System.out.println("3.Exit");
        		ch = Account.sc.nextInt();
        		switch(ch)
        		{

        			case 1:{
        				s.calculateIntrest();
        				break;
        			}
        			case 2:{
        				System.out.println("Enter the Amount to be withdrawn : - ");
        				double amt1 = Account.sc.nextInt();;
        				s.withdraw(amt1);
        				break;
        			}
        			case 3:{
        				System.out.println("Exiting...");;
        				break;
        			}
        			default:{
        				System.out.println("Wrong Input");
        				return;
        			}
        			
        		}
        	}while(ch > 0 && ch < 3);
        		s.getAccount();
        		s.getSavings();
        		break;
        	}case 2:{
        		int ch;
        		Current c = new Current();
        		c.setAccount();
        		c.setCurrent();
        		do{
        		System.out.println("1.Withdraw Amount");
        		System.out.println("2.Exit");
        		System.out.println("Press 1 to withdraw amount..");
        		ch = Account.sc.nextInt();
        		switch(ch)
        		{
        			case 1:{
        				System.out.println("Enter the Amount to be withdrawn : - ");
        				double amt1 = Account.sc.nextInt();;
        				c.withdraw(amt1);
        				break;
        			}
        			case 2:{
        				System.out.println("Exiting...");
        				ch = -1;
        				break;
        			}
        			default:{
        				System.out.println("Invalis Input");
        				return;
        			}
        			
        		}
        	}while(ch == 1);
        		System.out.println("Is this lasts date of the Month : - ");
        		boolean mon = Account.sc.nextBoolean();
        		if(mon == true)
        			c.deductServiceCharge();

        		c.getAccount();
        		c.getCurrent();
        		break;
        	}
        	default:{
        				System.out.println("Wrong Input");
        				return;
        			}

        }
    }
        
}