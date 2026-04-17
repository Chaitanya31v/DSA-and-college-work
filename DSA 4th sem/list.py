v = [1,2,3,4,5,1,1,1,1,1,1,1,1,6,7,8]
#m = {}
m = dict()
for i in v :
    m[i] = m.get(i,0) + 1

print(m)
# hasing complexity --> order of one for one element 
#for n --> order of n

