//a collection of static methods for operating on binary search trees
public abstract class BSTUtil extends TreeUtil
{
	//precondition:  t is a binary search tree in ascending order
	//postcondition: returns true if t contains the value x;
	//               otherwise, returns false
	public static boolean contains(TreeNode t, Comparable x, TreeDisplay display)
	{
		display.visit(t);

		if (t == null) return false;

		int cmp = x.compareTo(t.getValue());

		if (cmp == 0) return true;
		else if (cmp < 0) return contains(t.getLeft(), x, display);
		else return contains(t.getRight(), x, display);
	}


	//precondition:  t is a binary search tree in ascending order
	//postcondition: if t is empty, returns a new tree containing x;
	//               otherwise, returns t, with x having been inserted
	//               at the appropriate position to maintain the binary
	//               search tree property; x is ignored if it is a
	//               duplicate of an element already in t; only one new
	//               TreeNode is created in the course of the traversal
	public static TreeNode insert(TreeNode t, Comparable x, TreeDisplay display)
	{
		display.visit(t);

		if (t == null) {
			return new TreeNode(x);   // only new node created
		}

		int cmp = x.compareTo(t.getValue());

		if (cmp < 0) {
			t.setLeft(insert(t.getLeft(), x, display));
		}
		else if (cmp > 0) {
			t.setRight(insert(t.getRight(), x, display));
		}
		// if cmp == 0 -> duplicate, do nothing

		return t;
	}


	//precondition:  t is a binary search tree in ascending order
	//postcondition: returns a pointer to a binary search tree,
	//               in which the value at node t has been deleted
	//               (and no new TreeNodes have been created)
	private static TreeNode deleteNode(TreeNode t, TreeDisplay display)
	{
		display.visit(t);

		// case 1: no children
		if (t.getLeft() == null && t.getRight() == null) {
			return null;
		}

		// case 2: one child
		if (t.getLeft() == null) return t.getRight();
		if (t.getRight() == null) return t.getLeft();

		// case 3: two children → replace value with successor
		TreeNode succParent = t;
		TreeNode succ = t.getRight();

		// find leftmost node in right subtree
		while (succ.getLeft() != null) {
			succParent = succ; 
			succ = succ.getLeft(); 
		} 

		// replace t's value with successor's value
		t.setValue(succ.getValue());

		// delete successor
		if (succParent == t) {
			// successor was right child
			succParent.setRight(succ.getRight());
		} else {
			// successor was deeper
			succParent.setLeft(succ.getRight());
		}

		return t;
	}

	//precondition:  t is a binary search tree in ascending order
	//postcondition: returns a pointer to a binary search tree,
	//               in which the value x has been deleted (if present)
	//               (and no new TreeNodes have been created)
	public static TreeNode delete(TreeNode t, Comparable x, TreeDisplay display)
	{
		display.visit(t);

		if (t == null) return null;

		int cmp = x.compareTo(t.getValue());

		if (cmp < 0) {
			t.setLeft(delete(t.getLeft(), x, display));
		}
		else if (cmp > 0) {
			t.setRight(delete(t.getRight(), x, display));
		}
		else {
			// found it
			return deleteNode(t, display);
		}

		return t;
	}
}