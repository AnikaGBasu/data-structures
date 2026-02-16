#have a list - at most n elements
n = 5
k = 3
arr = []
sol = []

if (n != 0 and k != 0):
    arr.append(1)

#Exit Condition
#Candidate array is empty
while (len(arr) != 0):
    #checks if there are duplicates 
    #Candidate Qualification
    #The candidate has to be greater than the previous element in the solution
    while (len(arr)>=2 and arr[-2]>=arr[-1]):
        arr[-1] += 1
        #changes value to not be a duplicate
        
    #Range Validation
    #if you've added 1+max number of elements, pop the last element
    if (arr[-1]>n):
        arr = arr[:-1]
        if (len(arr) != 0):
            arr[-1] += 1
        continue #goes to beginning of while loop
        
    #print(arr)

    #Solution Identification
    #Checks if the length of the solution array is k
    if (len(arr) == k):
        print(f"found solution{arr}")
        sol.append(arr.copy())
        #print(sol)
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





#permutations

#start with arrr
#add 1
#is arr size of sol? (aka n)
#add another element (1)
#is that element alr in the arr, increment until it until not duplicate
#check last element, if greater than n, then pop and increment last one


#combinations

#start with arrr
#add 1
#is arr size of sample size? (aka k)
#add another element (1)
#is that element alr in the arr, increment until it 
# until not duplicate and greater than previous number
#add that to solution
#check last element, if greater than n, then pop and increment last one
# if not, keep incrementing




