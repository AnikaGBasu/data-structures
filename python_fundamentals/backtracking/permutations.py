#have a list - at most n elements
n = 3
arr = []
sol = []

if (n != 0):
    arr.append(1)

while (len(arr) != 0):

    #checks if there are duplicates 
    while (arr[-1] in arr[:-1]):
        #changes value to not be a duplicate
        arr[-1] += 1
    
    #if you've added 1+max number of elements, pop the last element
    if (arr[-1]>n):
        arr = arr[:-1]
        if (len(arr) != 0):
            arr[-1] += 1
        continue
        
    print(arr)

    if (len(arr) == n):
        print(f"found solution{arr}")
        sol.append(arr.copy())
        print(sol)
        arr[-1] += 1
    else:
        arr.append(1)

print(sol)

#check if duplicates in the array
#start by adding 1 
#check if duplicates in the array again
#there is a duplicate
#remove 1 
#add the next term (2)
#check if duplicates
#if size of arr is equal to n and there are no duplicates, then thats a solution
#pop the last element
#increment the prev element
#if you cant increment prev, pop
#if the list is empty, done



#recursion -- stack 