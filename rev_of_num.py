def reverse(n):
    rev=0
    while(n!=0):
        y=n%10
        rev=rev*10+y
        n=n//10
    print(f"{rev}")
if __name__=="__main__":
    n=(int(input("enter n:")))
    reverse(n)