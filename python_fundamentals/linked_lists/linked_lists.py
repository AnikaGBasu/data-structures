#node = element

class LinkedListNode():
    def __init__(self, data):
        self.data = data
        self.next = None

class LinkedList():
    def __init__(self):
        self.head = None
        self.tail = None

    def add(self, data):
        node = LinkedListNode(data)
        if (self.head == None):
            self.head = node
            self.tail = node
        else:
            self.tail.next = node
            self.tail = self.tail.next

    def remove(self, data):
        node = LinkedListNode(data)
        if (self.head == None):
            return
        if (self.tail == self.head and self.head.data == data):
            self.head = None
            self.tail = None
        elif self.head.data == data:
            self.head = self.head.next
        else:
            curr = self.head
            while curr.next: #while curr.next != None
                if curr.next.data == data:
                    if curr.next == self.tail:
                        self.tail = curr
                    curr.next = curr.next.next
                    break
                curr = curr.next
                
    
    def print_elements(self):
        curr = self.head
        while curr: #while curr != None
            print(curr.data, end=" ")
            curr = curr.next
        print()

    def recursive_print(self, node):
        if node == None:
            print()
        else:
            print(node.data)
            self.recursive_print(node.next)
    
    def iterate_elements(self):
        curr = self.head
        while(curr):
            yield curr.data
            curr = curr.next

def main():
    ll = LinkedList()
    ll.print_elements()
    ll.add(2)
    ll.print_elements()
    ll.add(4)
    ll.print_elements()
    ll.add(9)
    ll.print_elements()
    ll.remove(4)
    ll.print_elements()
    ll.remove(9)
    ll.print_elements()
    ll.remove(2)
    ll.print_elements()
    ll.recursive_print(ll.head)
        
main()

