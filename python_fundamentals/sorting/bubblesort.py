arr = [4, 2, 6, 9, 3, 6, 2, 3, 0, 11, 28, 49, 37, 42, 37, 41, 23, 84, 53, 57, 1, 100]
print(len(arr))

count = 0
needsSorting = True
while (needsSorting):
    count+=1
    needsSorting = False
    for i in range(len(arr)-1):
        if len(arr)>1 and arr[i]>arr[i+1]: 
            temp = arr[i]
            arr[i] = arr[i+1]
            arr[i+1] = temp
            needsSorting = True
            #arr.swap(i, i+1)

print(count)
print(arr)
