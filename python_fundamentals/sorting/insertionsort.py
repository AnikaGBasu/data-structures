arr = [4, 2, 6, 9, 3, 6]
print(len(arr))


for outer in range(1, len(arr)):
    currIn = outer-1
    temp = arr[outer]
    while(currIn>=0 and arr[currIn]>temp):
        arr[currIn+1]=arr[currIn]
        currIn-=1
    arr[currIn+1] = temp

print(arr)