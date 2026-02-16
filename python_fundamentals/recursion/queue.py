class QueueNode():
    def __init__(self, data):
        self.data = data
        #self.prev = None
        self.next = None

#head/tail = front/rear
class Queue():
    def __init__(self):
        self.front = None
        self.rear = None

    #enqueue = add elements to the rear
    def enqueue(self, data):
        node = QueueNode(data)

        if self.rear:
            self.rear.next = node
            self.rear = node
        else:
            self.front = node
            self.rear = node
    
    #enqueue = remove elements from the front
    def dequeue(self):
        if self.front:
            temp = self.front.data
            self.front = self.front.next
            if self.front == None:
                self.rear = None
            return temp
        else:
            return None

    def print_elements(self):
        curr = self.front
        while curr: #while curr != None
            print(curr.data, end=" ")
            curr = curr.next
        print()

    def __str__(self):
        curr = self.front
        queue_str = ""
        while curr: #while curr != None
            queue_str += f"{curr.data} "
            curr = curr.next
        return queue_str
"""
q = Queue()
q.enqueue(3)
q.enqueue(4)
q.enqueue(5)
q.enqueue(7)
q.print_elements()
print(q.dequeue())
q.print_elements()
print(q.dequeue())
q.print_elements()
print(q.dequeue())
q.print_elements()
print(q.dequeue())
q.print_elements()
print(q.dequeue())
q.print_elements()
"""
