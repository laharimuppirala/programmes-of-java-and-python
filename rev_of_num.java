import java.io.*;
import java.util.*;
class rev_of_num
{
    void display(int n)
    {
       
       int rev=0;
       while(n!=0)
       {
        int y=n%10;
        rev=rev*10+y;
        n=n/10;
       }
    System.out.println(rev);
    }
    public static void main(String args[])
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter n:");
        int n=scan.nextInt();
        rev_of_num obj=new rev_of_num();
        obj.display(n);
    }
}