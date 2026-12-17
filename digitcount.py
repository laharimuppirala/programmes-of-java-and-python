def digitcount(n):
    count=0
    while(n!=0):
        count=count+1
        n=n//10
    print(count)
if __name__=="__main__":
    n=int(input("enter n:"))
    digitcount(n)