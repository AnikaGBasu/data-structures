arr = [4, 2, 6, 9, 3, 6, 2, 3, 0, 11, 28, 49, 37, 42, 37, 41, 23, 84, 53, 57, 1, 100]
print(len(arr))

for outer in range (len(arr)):
    currIn=outer
    min = currIn
    for inner in range(outer+1, len(arr)):
        if arr[inner]<arr[min]:
            min = inner
    temp = arr[currIn]
    arr[currIn] = arr[min]
    arr[min] = temp
print(arr)

