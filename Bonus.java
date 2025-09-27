import java.util.*;

class Bank
{
    int acc_no;
    String name;
    char gender;
    int balance;
    void set_cus()
    {
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Enter your Account no: - ");
        acc_no = sc.nextInt();
        System.out.println("Enter your  Name: - ");
        name = sc.next();
        System.out.println("Enter your Gender: - (F for Female & M for Male)");
        gender = sc.next().charAt(0);
        System.out.println("Enter your Balance: - ");
        balance = sc.nextInt();
        sc.close();
    }
    void get_cus()
    {
        System.out.println("Account no: - " + acc_no);
        System.out.println("Name: - " + name);
        System.out.println("Gender: - " + gender);
        
        System.out.println("Balance: - " + balance);
    }
    void calc()
    {
        if(gender == 'M')
        {
            balance += (balance*0.02F);
            System.out.println("Bonus : -" + (balance*0.02F) );
        }
        else if(gender == 'F' )
        {
        if(balance >5000)
        {
            balance += (0.05F*balance);
            System.out.println("Bonus : -" + (balance*0.05F) );
        }
        else 
        {
            balance += (balance*0.02F);
            System.out.println("Bonus : -" + (balance*0.02F) );
        }
        }
        else
        {
            System.out.println("Invalis Input In Gender Field");
        }
        
    }
        
}

public class Bonus {
    public static void main(String args[])
    {
        Bank b1 = new Bank();
        b1.set_cus();
        b1.calc();
        b1.get_cus();
    }
}
