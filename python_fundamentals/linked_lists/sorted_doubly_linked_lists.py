#node = element

class DoubleLinkedListNode():
    def __init__(self, data):
        self.data = data
        self.next = None
        self.prev = None 

class SortedDoubleLinkedList():
    def __init__(self):
        self.head = None
        self.tail = None

    def add(self, data):
        node = DoubleLinkedListNode(data)
        #if there are no elements
        if (self.head == None):
            self.head = node
            self.tail = node
        elif (self.head == self.tail and self.head):
            if node.data>self.head.data:
                self.head.next = node
                node.prev = self.head
                self.tail = node
            else:
                self.head.prev = node
                node.next = self.head
                self.head = node
        else:
            #self.tail.prev = DoubleLinkedListNode(self.head)
            curr = self.head
            while curr:
                #import pdb; pdb.set_trace()
                if node.data > curr.data:
                    curr = curr.next
                else:
                    curr = curr.prev
                    node.next = curr.next
                    curr.next.prev = node
                    curr.next = node
                    node.prev = curr
                    return 
            
            self.tail.next = node
            node.prev = self.tail
            self.tail = node


            #node.prev = self.tail
            #self.tail.next = node
            #self.tail = self.tail.next

    def remove(self, data):
        #node = DoubleLinkedListNode(data)
        if (self.head == None):
            return
        #if there is only one element
        if (self.tail == self.head and self.head.data == data):
            self.head = self.tail = None
        #if the head is the element to remove
        elif self.head.data == data:
            self.head = self.head.next
            self.head.prev = None
        else:
            curr = self.head
            while curr.next: #while curr.next != None
                #check if next is the element to remove
                if curr.next.data == data:
                    #if the tail is the element to remove
                    if curr.next == self.tail:
                        self.tail = curr
                    curr.next = curr.next.next
                    #have to recheck whether curr.next is none
                    if curr.next:
                        curr.next.prev = curr
                    break
                curr = curr.next
                
    
    def print_elements(self):
        curr = self.head
        while curr: #while curr != None
            print(curr.data, end=" ")
            curr = curr.next
        print()

    def print_elements_reverse(self):
        curr = self.tail
        while curr:
            print(curr.data, end=" ")
            curr = curr.prev
        print()

def main():
    ll = SortedDoubleLinkedList()
    ll.print_elements()
    ll.add(2)
    ll.print_elements()
    ll.add(4)
    ll.print_elements()
    ll.add(9)
    ll.print_elements()
    ll.print_elements_reverse()
    ll.add(5)
    ll.print_elements()
    ll.print_elements_reverse()
    ll.remove(4)
    ll.print_elements()
    ll.remove(9)
    ll.print_elements()
    ll.remove(2)
    ll.print_elements()
        
main()

