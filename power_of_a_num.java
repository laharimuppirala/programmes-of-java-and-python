import java.io.*;
import java.util.*;
class power_of_a_num
{
    static int power(int a,int b)
    {
        int pow=1;
        for(int i=0;i<=b;i++)
        {
            pow=pow*a;
        }
        return pow;
    }
    public static void main(String args[])
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter n1:");
        int n1=scan.nextInt();
        System.out.println("enter n2:");
        int n2=scan.nextInt();
        power_of_a_num obj=new power_of_a_num();
        int result=obj.power(n1,n2);
        System.out.println("the power of given num is:"+result);
    }
}