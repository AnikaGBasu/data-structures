arr = [4, 2, 6, 9, 3, 6, 2, 3, 0, 11, 28, 49, 37, 42, 37, 41, 23, 84, 53, 57, 1, 100]

def quickSort(arr):
    if len(arr) > 1:
        pivot = arr[len(arr)//2]

        leftArr = [x for x in arr if x < pivot]
        rightArr = [x for x in arr if x > pivot]
        middleArr = [x for x in arr if x == pivot]

        return quickSort(leftArr) + middleArr + quickSort(rightArr) 
   
    else:
        return arr

print(quickSort(arr))