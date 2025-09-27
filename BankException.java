import java.util.*;
class MyException extends Exception{
	public String toString(){
		return "Negative Balance is impossible in a Savings account ";
	}
}
class BankException
{
	public static void main(String[] args) {
	String name;
	int id;
	int bal;
	char gender;
	Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name of the emplopyee : - ");
		name = sc.nextLine();
		System.out.println("Enter the Id of the Employee : - ");
		id = sc.nextInt();
		System.out.println("Enter the Balance of the Employee : - ");
		bal = sc.nextInt();
		System.out.println("Enter the Gender of the Employee : - ");
		gender = sc.next().charAt(0);
		try{
			
			if(bal < 0 || bal > 100000)
			{
				throw new MyException();
			}
			else	
			{

		System.out.println("Name : - " +  name);
		System.out.println("Id : - " +  id);
		System.out.println("Balance : - " +  bal);
		System.out.println("Gender : - " +  gender);
			}		
		}
		catch (MyException e)
		{
			System.out.println("Error Message : - " + e);
		}
	}
}