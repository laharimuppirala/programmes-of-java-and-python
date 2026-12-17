n=int(input("enter a num:"))
flag=1
for i in range(2,n):
    remainder=n%2
    if(remainder==0):
        flag=flag+1
        break
if(flag==2):
    {
        print("not prime")
    }
else:
    print("prime")