def prime(n):
    for i in range(2,n):
        if(n % i == 0):
            return "NO"
            break;
    return "YES"


t  = int(input())
print(prime(t))
