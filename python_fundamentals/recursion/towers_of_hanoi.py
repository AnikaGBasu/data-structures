#1 disk: 1 move
#2 disks: 1 move for top disk, 1 move for big disk, 1 move for top disk
#3 disks: 3 moves for top two, 1 for big disk, 3 moves for top two
#4 disks: 7 moves for top three, 1 for big disk, 7 moves for top three

def towers_of_hanoi(numDisks, source, middle, target):
    if numDisks == 1:
        print("Move disk 1 from " + source + " to " + target + ".")
    else:
        towers_of_hanoi(numDisks-1, source, target, middle) 
        print("Move disk " + str(numDisks) + " from " + source + " to " + target + ".")
        towers_of_hanoi(numDisks - 1, middle, source, target)

towers_of_hanoi(4, "A", "B", "C")

#Big O notation: 2^n    