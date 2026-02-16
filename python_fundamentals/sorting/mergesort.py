class MergeSort:
    def __init__(self, array):
        self.array = array

    def merge(self, left, right):
        merged = []
        l = r = 0

        while l < len(left) and r < len(right):
            if left[l] <= right[r]:
                merged.append(left[l])
                l += 1
            else:
                merged.append(right[r])
                r += 1
        
        merged.extend(left[l:])
        merged.extend(right[r:])

        return merged

    def sort(self, array):
        if len(array) > 1:
            mid = len(array) // 2
            left_half = self.sort(array[:mid])
            right_half = self.sort(array[mid:])

            return self.merge(left_half, right_half)
        else:
            return array
    
# Example usage:
if __name__ == "__main__":
    arr = [4, 2, 6, 9, 3, 6, 2, 3, 0, 11, 28, 49, 37, 42, 37, 41, 23, 84, 53, 57, 1, 100]
    sorter = MergeSort(arr)
    sorted_arr = sorter.sort(arr)
    print(sorted_arr)
