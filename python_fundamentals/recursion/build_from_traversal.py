from tree import Tree, TreeNode

def build_tree_from_in_post(in_order, post_order):
    def splitter(in_ord, post_ord):
        if len(in_ord) < 1:
            return None
        #print(in_ord, post_ord)
        # The last element in post_order is the root of the current subtree
        root_val = post_ord[-1]
        root = TreeNode(root_val)

        # Find the index of the root in in-order traversal
        in_index = in_ord.index(root_val)

        root.right = splitter(in_ord[in_index+1:], post_ord[in_index:len(post_ord)-1])
        root.left = splitter(in_ord[:in_index], post_ord[:in_index])
        

        return root

    topRoot = splitter(in_order, post_order)
    returnTree = Tree()
    returnTree.root = topRoot
    return returnTree

inorder1 = [4, 2, 5, 1, 6, 3, 7]
postorder1 = [4, 5, 2, 6, 7, 3, 1]
print(inorder1)
print(postorder1)

tree = build_tree_from_in_post(inorder1, postorder1)

tree.in_order_traversal(tree.root)
print()
tree.post_order_traversal(tree.root)
print()
tree.pre_order_traversal(tree.root)

#manually create a more complicated tree & test it out