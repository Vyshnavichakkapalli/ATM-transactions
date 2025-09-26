import java.util.*;
public class ATM
{
    public static long displayBal(long bal)
    {
        System.out.println();
        System.out.println("Available Balance:"+bal);
        return bal;
    }
    
    public static long deposit(long bal, long d, Scanner sc)
    {
        if(d<1)
        {
            System.out.println("Ammount should be greater than 0");
            return bal;
        }
        bal+=d;
        System.out.println();
        System.out.println("Successfully deposited");
        sc.nextLine();
        System.out.println("Display Balance after depositing?");
        String s=sc.nextLine();
        if(s.equalsIgnoreCase("yes"))
        {
            displayBal(bal);
        }
        return bal;
    }
    
    public static long withdraw(long bal, long w, Scanner sc)
    {
        if(w>bal)
        {
            System.out.println("Insufficient Balance");
            return bal;
        }
        if(w<1)
        {
            System.out.println("Ammount should be greater than 0");
            return bal;
        }
        else
        {
            bal-=w;
            System.out.println();
            System.out.println(w+" Rupees Withdrawn");
            System.out.println("Display Balance after withdrawing?");
            sc.nextLine();
            String s=sc.nextLine();
            if(s.equalsIgnoreCase("yes"))
            {
                displayBal(bal);
            }
        }
        return bal;
    }
    
    public static long transfer(long bal, long t, long acc, Scanner sc)
    {
        if(t>bal)
        {
            System.out.println("Insufficient Balance");
        }
        else
        {
            sc.nextLine();
            System.out.println("Are you sure want to transfer "+t+" Rupees to account number:"+acc);
            String s=sc.nextLine();
            if(s.equalsIgnoreCase("YES"))
            {
                bal-=t;
                System.out.println();
                System.out.println(t+" Rupees Transfered");
                System.out.println("Display Balance after transferring?");
                String st=sc.nextLine();
                if(st.equalsIgnoreCase("yes"))
                {
                    displayBal(bal);
                }
            }
            else
            {

                System.out.println("Transaction declined");
            }
        }
        return bal;
    }    
    

    public static void main(String arg[])
    {
        Scanner sc=new Scanner(System.in);
        long bal=0;
        int op;
        System.out.print("Enter four digit pin:");
        int pin=sc.nextInt();
        if(pin==1234)
        {
            do
            {
                System.out.print("\n1.Check Balance"
                            +"\n2.Money Deposit"
                            +"\n3.Money Withdraw"
                            +"\n4.Money Transfer"
                            +"\n5.Exit"
                            +"\nSelect operation:");
                op=sc.nextInt();
                switch (op)
                {
                    case 1:
                        bal=displayBal(bal);
                    break;
                    
                    case 2:
                        System.out.println();
                        System.out.println("Maximum limit is: "+Long.MAX_VALUE);
                        System.out.print("Enter amount you want to deposit:");
                        long d=sc.nextLong();
                        bal=deposit(bal,d,sc);
                    break;
    
                    case 3:
                        System.out.println();
                        System.out.print("Enter amount you want to withdraw:");
                        long w=sc.nextLong();
                        bal=withdraw(bal,w,sc);
                    break;
    
                    case 4:
                        System.out.println();
                        System.out.print("Enter 9 digit account number to transfer:");
                        long acc=sc.nextLong();
                        long n=acc;
                        int c=0;
                        while(n>0)
                        {
                            c++;
                            n/=10;
                        }
                        if(c==9)
                        {
                            System.out.println();
                            System.out.print("Enter amount you want to transfer:");
                            long t=sc.nextLong();
                            bal=transfer(bal,t,acc,sc);
                        }
                        else
                        {
                            System.out.print("Invalid account number");
                        }
                    break;

                    case 5:
                        System.out.println("Log outted successfully");
                    break;
    
                    default:
                        System.out.print("Invalid Operation");
                    break;
                }
            }while(op!=5);
        }
        else
        {
            System.out.print("Incorrect pin");
        }
    }
}