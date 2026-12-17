import java.io.*;
import java.util.*;
class armstrong
{
    static int digitcount(int n)
    {
        int count=0;
        while(n!=0)
        {
            count++;
            n=n/10;
        }
        return count;
    }
    static int power(int a,int b)
    {
        int pow=1;
        for(int i=1;i<=b;i++)
        {
            pow=pow*a; 
        }
        return pow;
    } 
    static int checkarmstrong(int n)
    {
        int sum=0;
        int d=digitcount(n);
        while(n!=0)
        {
            int y=n%10;
            int res=power(y,d);
            sum=sum+res;
            n=n/10;
        }
        return sum;
    } 
    public static void main(String args[])
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter n:");
        int n=scan.nextInt();
        int result=checkarmstrong(n);
        if (result==n)
        {
            System.out.println("armstrong");
        }
        else
        {
            System.out.println("not");
        }
    } 
}   
