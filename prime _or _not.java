import java.io.*;
import java.util.*;
class prime_or_not
{
    public static void main(String args[])
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter n:");
        int n=scan.nextInt();
        int flag=1;
        for(int i=2;i<n;i++)
        {
            int remainder=n%2;
            if(remainder==0)
            {
                flag++;
                break;
            }

        }
        if(flag==2)
        {
            System.out.println("not a prime number");
        }
        else
        {
            System.out.println("prime number");
        }
    }   
}