def pall(s):
    
    k = s[::-1]
    return k == s

def d_t_b(n):
    s = ""
    while(n):
        s += str(n%2)
        n //= 2
    return s

n = int(input())

s = d_t_b(n)
s = s[::-1]

f = pall(s)


if n % 2 and f:
    print("YES")
else:
    print("NO")