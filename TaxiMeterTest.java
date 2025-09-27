import java.util.*;

class TaxiMeter {
    private int taxino;
    private String name;
    private float Km;
    float rate;
    float bill;
    float fbill;

    static Scanner sc = new Scanner(System.in);

    TaxiMeter() {
        rate = 0;
    }

    public void input() {
        System.out.println("Enter the Taxi no: ");
        taxino = sc.nextInt();

        System.out.println("Enter the Passenger's Name: ");
        sc.nextLine();  // consume leftover newline
        name = sc.nextLine();

        System.out.println("Enter the Kilometers Travelled: ");
        Km = sc.nextFloat();
    }

    public void calculate() {
        if (Km <= 10)
            rate = 25;
        else if (Km > 10 && Km <= 60)
            rate = 22;
        else if (Km > 60 && Km <= 120)
            rate = 18;
        else if (Km > 120 && Km <= 200)
            rate = 15;
        else if (Km > 200)
            rate = 10;
        else
            System.out.println("Invalid Input for Km");

        bill = rate * Km;
        fbill = bill + 0.09F * bill;  // adding 9% GST
    }

    public void display() {
    	System.out.println("Taxi No         Name         Kilometers Travelled         GST         Final Bill Amount");
        System.out.println(taxino+ "            " + name +"            "+ Km +"                         "  +0.09F * bill + "   " +fbill);
        
    }
}

class TaxiMeterTest {
    public static void main(String[] args) {
        System.out.print("Enter the No of Objects you want to enter: ");
        int n = TaxiMeter.sc.nextInt();

        TaxiMeter[] t = new TaxiMeter[n];

        for (int i = 0; i < n; i++) {
            t[i] = new TaxiMeter();
            t[i].input();
        }

        for (int i = 0; i < n; i++) {
            t[i].calculate();
            t[i].display();
        }
    }
}
