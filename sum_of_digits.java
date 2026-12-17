import java.io.*;
import java.util.*;
class sum_of_digits
{
void digits(int n)
{
    int sum=0;
    while(n!=0)
    {
        int y=n%10;
        sum=sum+y;
        n=n/10;
    }
    System.out.println(sum);
}
public static void main(String[]args)
{
    Scanner scan=new Scanner(System.in);
    System.out.println("enter n");
    int n=scan.nextInt();
    sum_of_digits s=new sum_of_digits();
    s.digits(n);
}
}
