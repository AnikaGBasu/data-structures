#node = element

class StackNode():
    def __init__(self, data):
        self.data = data
        self.next = None
    
    def __str__(self):
        return str(self.data)

#variables = properties = members = fields
class Stack():
    #like a constructor, special method
    #self = this (but need to pass as parameter)
    #first parameter is always self
    def __init__(self):
        self.head = None
        self.tail = None

    def push(self, data):
        node = StackNode(data)
        if (self.head == None):
            self.head = node
            self.tail = node
        else:
            node.next = self.head
            self.head = node

    #head is top
    def pop(self):
        if (self.head):
            data = self.head.data
            self.head = self.head.next
            return data
        else:
            return None
    
    def peek(self):
        if (self.head):
            return self.head.data        
        else:
            return None 
    
    def print_elements(self):
        curr = self.head
        while curr: #while curr != None
            print(curr.data, end=" ")
            curr = curr.next
        print()

def main():
    stack = Stack()
    stack.print_elements()
    stack.push(2)
    stack.print_elements()
    stack.push(4)
    stack.print_elements()
    stack.push(9)
    stack.print_elements()
    print(stack.pop())
    stack.print_elements()
    print(stack.pop())
    stack.print_elements()
    print(stack.pop())
    stack.print_elements()
        
#main()

