import java.io.*;
import java.util.*;
class print_each_digit
{
void printEachDigit(int n)
{
    int sum=0;
    while(n!=0)
    {
        int y=n%10;
        System.out.println(y);
        n=n/10;
    }
}
 
public static void main(String [] args)
{
    Scanner scan=new Scanner(System.in);
    System.out.println("enter n:");
    int n=scan.nextInt();
    print_each_digit p = new print_each_digit();
    p.printEachDigit(n);
}
}  
