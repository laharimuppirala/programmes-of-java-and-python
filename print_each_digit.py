def printEachDigit(n):
    sum=0
    while(n!=0):
        y=n%10
        print(y)
        n=n//10
    
if __name__=="__main__":
     n=int(input("enter num:"))
     printEachDigit(n)