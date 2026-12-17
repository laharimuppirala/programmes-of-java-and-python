import java.io.*;
import java.util.*;
class digitcount
{
void digit(int n)
{
    int count=0;
    while(n!=0)
    {
        count++;
        n=n/10;
    }
    System.out.println(count);
}
public static void main(String [] args)
{
    Scanner scan=new Scanner(System.in);
    System.out.println("enter n:");
    int n=scan.nextInt();
    digitcount d=new digitcount();
    d.digits(n);
}
}