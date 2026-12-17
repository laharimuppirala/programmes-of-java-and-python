def sum_of_digits(n):
    sum=0;
    while(n!=0):
        y=n%10
        sum=sum+y
        n=n//10
    print(sum)
if __name__=="__main__":
    n=int(input("enter n:"))
    sum_of_digits(n)