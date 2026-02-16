from linked_lists.linked_lists import LinkedList
from stacks.stack import Stack

linked_list = LinkedList()

for i in range(5):
    linked_list.add(i)

reversed_linked_list = LinkedList()
stack = Stack()

for data in linked_list.iterate_elements():
    stack.push(data)

while stack.peek() != None:
    reversed_linked_list.add(stack.pop())

for data in reversed_linked_list.iterate_elements():
    print(data)