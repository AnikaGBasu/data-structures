from queue import Queue

class TreeNode():
    def __init__(self, data):
        self.data = data
        self.left = None
        self.right = None
    

class Tree():
    def __init__(self):
        self.root = None
    
    def recursive_add(self, root, data):
        if data<root.data:
            if root.left == None:
                root.left = TreeNode(data)
            else:
                self.recursive_add(root.left, data)
        else:
            if root.right == None:
                root.right = TreeNode(data)
            else:
                self.recursive_add(root.right, data)

    def add(self, data):
        if self.root == None:
            self.root = TreeNode(data) 
        else:
            self.recursive_add(self.root, data)
    
    def in_order_traversal(self, node):
        if node: #if node != None
            self.in_order_traversal(node.left)
            print(node.data, end="")
            self.in_order_traversal(node.right)

    def pre_order_traversal(self, node):
        if node:  # if node != None
            print(node.data, end="")
            self.pre_order_traversal(node.left)
            self.pre_order_traversal(node.right)
    
    def post_order_traversal(self, node):
        if node:  # if node != None
            self.post_order_traversal(node.left)
            self.post_order_traversal(node.right)
            print(node.data, end="")

    def reverse_in_order_traversal(self, node):
        if node:
            self.reverse_in_order_traversal(node.right)
            print(node.data)
            self.reverse_in_order_traversal(node.left)

    def breadth_first_traversal(self):
        if self.root:
            q = Queue()
            q.enqueue(self.root)
            self.bft_recursive(q)

    def bft_recursive(self, queue):
        node = queue.dequeue()
        if node:
            print(node.data)
            #import pdb; pdb.set_trace()
            if node.left: #don't want to add Nones
                queue.enqueue(node.left)
            if node.right:
                queue.enqueue(node.right)
            self.bft_recursive(queue)

    
"""
tree = Tree()
tree.add(5)
tree.add(3)
tree.add(1)
tree.add(2)
tree.add(7)


print("In-order Traversal:")
tree.in_order_traversal(tree.root)

print("\nPre-order Traversal:")
tree.pre_order_traversal(tree.root)

print("\nPost-order Traversal:")
tree.post_order_traversal(tree.root)

print("\Reverse In-order Traversal:")
tree.reverse_in_order_traversal(tree.root)

print("\Breadth first traversal:")
tree.breadth_first_traversal()


#change other methods to call them without a parameter

"""