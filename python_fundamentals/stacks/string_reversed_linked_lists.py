from linked_lists.linked_lists import LinkedList
from stacks.stack import Stack

input_string = "hello"

linked_list = LinkedList()

for char in input_string:
    linked_list.add(char)

reversed_linked_list = LinkedList()
stack = Stack()

for data in linked_list.iterate_elements():
    stack.push(data)

while stack.peek() != None:
    reversed_linked_list.add(stack.pop())

for data in reversed_linked_list.iterate_elements():
    print(data)
