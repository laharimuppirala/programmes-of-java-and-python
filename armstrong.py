def digitcount(n):
    count=0
    while(n!=0):
        count=count+1
        n=n//10
    return count
def power(a,b):
    pow=1
    for i in range(1,b+1):
        pow=pow*a
    return pow
def checkarmstrong(n):
    sum=0
    d=digitcount(n)
    while(n!=0):
        y=n%10
        res=power(y,d)
        sum=sum+res
        n=n//10
    return sum
if __name__=="__main__":
    n=int(input("enter n:"))
    result=checkarmstrong(n)
    if(result==n):
        print("armstrong")
    else:
        print("not")
    