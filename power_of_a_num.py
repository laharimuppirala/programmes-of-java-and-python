def power(a,b):
    pow=1
    for i in range(1,b+1):
        pow=pow*a
    return pow
if __name__=="__main__":
    a=int(input("enter a:"))
    b=int(input("enter b:"))
    result=power(a,b)
    print(f"the power of {a} to the {b} is: {result}")
