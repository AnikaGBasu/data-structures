#have a list - at most n elements
n = 16
arr = []
sol = []

if (n != 0):
    arr.append(0)

#Exit Condition
#Candidate array is empty
while (len(arr) != 0):
    #print(arr)
    changed = True
    #checks if there are duplicates 
    #Candidate Qualification
    ##The candidate cannot be a duplicate
    while (changed):
        #print(arr)
        changed = False
        if (arr[-1] in arr[:-1]):
            changed = True
        
        for i in range(len(arr)-1):
            if abs(len(arr)-1-i) == abs(arr[-1]-arr[i]):
                changed = True
        
        if (changed):
            arr[-1]+=1
        
    #Range Validation
    #if you've added 1+max number of elements, pop the last element
    if (arr[-1]>=n):
        arr = arr[:-1]
        if (len(arr) != 0):
            arr[-1] += 1
        continue #goes to beginning of while loop
        
    #print(arr)

    #Solution Identification
    #Checks if the length of the solution array is k
    if (len(arr) == n):
        print(f"found solution{arr}")
        sol.append(arr.copy())
        #print(sol)
        arr[-1] += 1
    else:
        arr.append(0)

print(sol)
print(len(sol))

#combinations

#start with arrr
#add 0
#is arr size of sample size? (aka k)
#add another element (1)
#is that element alr in the arr, increment until it 
# until not duplicate and greater than previous number
#add that to solution
#check last element, if greater than n, then pop and increment last one
# if not, keep incrementing

## n queens

#start with arr
#add 0
#is arr size of sample  (n)
#add another element
#is that element a diagonal or a duplicate, increment until not
#add to solution 
#if it is n then you pop and increment previous 




