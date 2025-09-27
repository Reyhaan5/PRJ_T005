import java.util.*;

class Job
{
    int job_no, level , basic_pay;
    String name;
    int ca,ea;
    float hra,gs ,inc_tax,net_sal;
    void set_job()
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter Your Job no : - ");
        job_no = sc.nextInt();
        System.out.println("Enter Your Name : - ");
        name = sc.next();
        System.out.println("Enter Your Job Level : - ");
        level = sc.nextInt();
        System.out.println("Enter Your Basic Pay : - ");
        basic_pay = sc.nextInt();
        sc.close();
    }
    void calc()
    {
         hra = basic_pay*0.25F;
        
        if(level == 1)
        {
            ca = 1000;
            ea = 500;
        }
        if(level == 2)
        {
            ca = 750;
            ea = 200;
        }
        if(level == 3)
        {
            ca = 500;
            ea = 100;
        }
        if(level == 4)
        {
            ca = 250;
            ea = 0;
        }
        gs = basic_pay + ca + ea + hra;
        if(gs <= 2000 )
        {
            inc_tax = 0;
            System.out.println("No Tax Deduction");
        }
        else if(gs > 2000 && gs <=4000)
        {
            inc_tax = gs*0.03f;
        }
        else if(gs >4000 && gs <=5000)
        {
            inc_tax = gs*0.05f;
        }
        else if(gs > 5000)
        {
            inc_tax = gs*0.08f;
        }
        net_sal = gs - inc_tax;
    }
    void get_job()
    {
        System.out.println("Job no : - " + job_no);
        System.out.println("Name : - " + name);
        System.out.println("Job Level : - " + level);
        System.out.println("Basic Pay : - " + basic_pay);
        System.out.println("House rent allowance : - " + hra);
        System.out.println("Conveyance allowance : - " + ca);
        System.out.println("Entertainment allowance : - " + ea);
        System.out.println("Tax on Income : - " + inc_tax);
        System.out.println("Gross Salary: - " + gs);
        System.out.println("Net Salary : - " + net_sal);
    }
}

public class Executive {
    public static void main(String args[])
    {
        Job j1 = new Job();
        j1.set_job();
        j1.calc();
        j1.get_job();
    }
}
