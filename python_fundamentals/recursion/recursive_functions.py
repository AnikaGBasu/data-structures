def factorial(num):
    if num == 1:
        return 1
    else:
        return num*factorial(num-1)

#print(factorial(5))

def fibonacci(num):
    if num < 1:
        return 0
    elif num <= 2:
        return 1
    else:
        return fibonacci(num-1) + fibonacci(num-2)
    
# for i in range(10):
#     print(fibonacci(i))

def sum_elements_list(arr):
    if len(arr) == 0:
        return 0
    else:
        return arr[0] + sum_elements_list(arr[1:])
    
arr = [1, 2, 3, 4, 5]
print(sum_elements_list(arr))