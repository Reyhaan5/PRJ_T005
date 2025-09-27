import java.util.Scanner;
class Electricity_bill
{
	public static void main(String args[]){
		String name;
		int no, units;
		float bill=0.0f;

		float sgst,cgst;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Consumer name :- " );
		name = sc.nextLine();
		System.out.println("Enter the consumer no :- " );
		no = sc.nextInt();
		System.out.println("Enter the no of units consumed :- " );
		units = sc.nextInt();
		if(units<= 200 )
		{
			bill = 0.5F *units;
		}
		else if(units> 200 && units<= 400 )
		{
			bill = 100 + 0.65F *(units-200);
		}
		else if(units> 400 && units<= 600 )
		{
			bill = 230 + 0.8F *(units-400);
		}
		else if(units> 600 )
		{
			bill = 390 + 1.0F *(units-600);
		}
		sgst =  0.06F*bill;
		cgst =  0.05F*bill;
		float total_bill = bill + sgst + cgst;
		System.out.println("Customer name:- " + name);
		System.out.println("Customer no:- " + no);
		System.out.println("Consumed Units:- " + units);
		System.out.println("Bill:- " + bill  );
		System.out.println("SGST:- " + sgst);
		System.out.println("CGST :- " + cgst );
		System.out.println("Totall Bill :- " + total_bill );


	}

}